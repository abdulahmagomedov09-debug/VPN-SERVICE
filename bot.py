
import logging
from telegram import (
    Update,
    ReplyKeyboardMarkup
)
from telegram.ext import (
    Application,
    CommandHandler,
    MessageHandler,
    ContextTypes,
    filters
)

TOKEN = "9278380910:AAF9nVB8SbWSaIiherlU4LQAm-fBS8Ks5Vo"

ADMIN_ID = 8525957312

TARIFFS = {
    "3 дня — 30 ₽": 30,
    "1 месяц — 199 ₽": 199,
    "3 месяца — 499 ₽": 499,
    "6 месяцев — 899 ₽": 899,
    "12 месяцев — 1499 ₽": 1499
}

MAIN_MENU = [
    ["📢 Реклама VPN"],
    ["💰 Тарифы"],
    ["🆘 Поддержка"],
    ["📖 Инструкция подключения"]
]

TARIFF_MENU = [
    ["3 дня — 30 ₽"],
    ["1 месяц — 199 ₽"],
    ["3 месяца — 499 ₽"],
    ["6 месяцев — 899 ₽"],
    ["12 месяцев — 1499 ₽"],
    ["⬅️ Главное меню"]
]


async def start(update: Update, context: ContextTypes.DEFAULT_TYPE):
    keyboard = ReplyKeyboardMarkup(
        MAIN_MENU,
        resize_keyboard=True
    )

    await update.message.reply_text(
        "🚀 Добро пожаловать в VPN СЕРВИС!\n\n"
        "Выберите раздел меню.",
        reply_markup=keyboard
    )


async def message_handler(update: Update, context: ContextTypes.DEFAULT_TYPE):
    text = update.message.text

    if text == "💰 Тарифы":
        keyboard = ReplyKeyboardMarkup(
            TARIFF_MENU,
            resize_keyboard=True
        )

        await update.message.reply_text(
            "💰 Выберите тариф VPN:",
            reply_markup=keyboard
        )

    elif text in TARIFFS:
        context.user_data["tariff"] = text
        context.user_data["price"] = TARIFFS[text]

        keyboard = ReplyKeyboardMarkup(
            [["💳 Оплатить"], ["⬅️ Главное меню"]],
            resize_keyboard=True
        )

        await update.message.reply_text(
            f"✅ Вы выбрали: {text}\n"
            f"💰 Цена: {TARIFFS[text]} ₽\n\n"
            "Нажмите «💳 Оплатить».",
            reply_markup=keyboard
        )

    elif text == "💳 Оплатить":
        if "tariff" not in context.user_data:
            await update.message.reply_text(
                "Сначала выберите тариф."
            )
            return

        await update.message.reply_text(
            "💳 Оплата через Т-Банк пока не подключена.\n"
            "Не переводите деньги по непроверенным реквизитам."
        )

    elif text == "📢 Реклама VPN":
        await update.message.reply_text(
            "📢 VPN СЕРВИС\n"
            "Выберите подходящий тариф и подключайтесь!"
        )

    elif text == "🆘 Поддержка":
        await update.message.reply_text(
            "🆘 Поддержка VPN СЕРВИС\n"
            "Напишите администратору."
        )

    elif text == "📖 Инструкция подключения":
        await update.message.reply_text(
            "📖 Инструкция подключения VPN\n"
            "Инструкция будет предоставлена после настройки сервера."
        )

    elif text == "⬅️ Главное меню":
        keyboard = ReplyKeyboardMarkup(
            MAIN_MENU,
            resize_keyboard=True
        )
        await update.message.reply_text(
            "Выберите раздел меню.",
            reply_markup=keyboard
        )

    else:
        await update.message.reply_text(
            "Пожалуйста, выберите кнопку меню."
        )


def main():
    logging.basicConfig(level=logging.INFO)

    app = Application.builder().token(TOKEN).build()

    app.add_handler(CommandHandler("start", start))
    app.add_handler(
        MessageHandler(
            filters.TEXT & ~filters.COMMAND,
            message_handler
        )
    )

    print("VPN СЕРВИС запущен!")
    app.run_polling()


if __name__ == "__main__":
    main()

