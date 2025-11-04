# FundsChecker Android App

A simple Android application to check fund/ETF information and prices.

## Features

- 📱 Clean Material Design interface
- 💰 Real-time fund price checking
- 📊 Mock data support for popular funds (SPY, QQQ, VTI, etc.)
- 🔌 Alpha Vantage API integration ready
- 🎨 Modern MVVM architecture

## Popular Fund Symbols to Try

- **SPY** - SPDR S&P 500 ETF
- **QQQ** - Invesco QQQ Trust
- **VTI** - Vanguard Total Stock Market ETF
- **VXUS** - Vanguard Total International Stock ETF
- **BND** - Vanguard Total Bond Market ETF

## Setup

The app works immediately with mock data. To use real market data:

1. Get a free API key from [Alpha Vantage](https://www.alphavantage.co/)
2. Replace `YOUR_API_KEY_HERE` in `FundRepository.kt`

## Installation

Download the latest APK from the [Releases](../../releases) section or build from source.

## Building

```bash
./gradlew assembleDebug
```

## Tech Stack

- **Kotlin** - Programming language
- **Android Jetpack** - Modern Android development
- **Material Design 3** - UI components
- **Retrofit** - API networking
- **Coroutines** - Asynchronous programming
- **MVVM** - Architecture pattern

## License

MIT License