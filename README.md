# Coinpaprika API Kotlin Client

[![Version](https://img.shields.io/badge/Version-0.5.3-blue.svg)](https://coinpaprika.com/pl/)
[![License](https://img.shields.io/cocoapods/l/CoinpaprikaAPI.svg?style=flat)](https://opensource.org/licenses/MIT)
[![Platform](https://img.shields.io/badge/Platform-Android-blue.svg?style=flat)](https://developer.android.com/about/)
![Kotlin 1.6.21](https://img.shields.io/badge/Kotlin-1.6.21-orange.svg)

This library is written in Kotlin and provides a way to retrieve data from [Coinpaprika.com API](https://api.coinpaprika.com/).
It uses [Retrofit](https://square.github.io/retrofit/), [Moshi](https://github.com/square/moshi) and [Kotlin coroutines](https://kotlinlang.org/docs/coroutines-overview.html).

## Installation
1. Add the following lines in your AndroidManifest.xml file
```xml
<uses-permission android:name="android.permission.INTERNET"/>
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE"/>
```

2. Edit module's build.gradle file to attach the library by adding this line into it's dependencies
```gradle
implementation 'com.coinpaprika:apiclient:$library_version'
```

## Usage
[Coinpaprika](https://coinpaprika.com) delivers full market data to the world of crypto: coin prices, volumes, market caps, ATHs, return rates and more.

Instantiate Retrofit service and proceed with the call:
```kotlin
val retrofit = Retrofit.Builder()
                   .baseUrl(COINPAPRIKA_BASE_URL)
                   .addConverterFactory(MoshiConverterFactory.create())
                   .client(OkHttpClient.Builder().build())
                   .build()
val tickersService: TickersService = retrofit.create()
val tickers = tickersService.getTickers() // this function needs to be called in a coroutine
                                          // it can throw an HttpException or an IOException
for (ticker in tickers) {
    println(ticker.name)
    // ticker.id - Coin identifier, to use in ticker(id:) method
    // ticker.name - Coin name, for example Bitcoin
    // ticker.symbol - Coin symbol, for example BTC
    // ticker.rank - Position in Coinpaprika ranking (by MarketCap)
    // ticker.priceUsd - Price in USD
    // ticker.priceBtc - Price in BTC
    // ticker.dailyVolumeUsd - Volume from last 24h in USD
    // ticker.marketCapUsd - Market Capitalization in USD
    // ticker.circulatingSupply - Circulating Supply
    // ticker.totalSupply - Total Supply
    // ticker.maxSupply - Maximum Supply
    // ticker.percentChange1h - Percentage price change in last 1 hour
    // ticker.percentChange24h - Percentage price change in last 24 hours
    // ticker.percentChange7d - Percentage price change in last 7 days
}
```

For any service method that takes an `id` (for example `TickersService.getTicker`,
`CoinsService.getCoin`, `TagsService.getTag`), wrap the
service with `withIdValidation()` if the id ever comes from a user or another
system. The wrapper rejects an empty id, "." and "..", and an id that contains a
path separator, a query or fragment delimiter, a percent sign, whitespace, a
control character or a non-ASCII character, before the request is built:
```kotlin
val coinsService: CoinsService = retrofit.create<CoinsService>().withIdValidation()
val coin = coinsService.getCoin(coinId) // throws IllegalArgumentException for a bad id
```

## More from CoinPaprika and DexPaprika

- MCP servers for AI assistants: [dexpaprika-mcp](https://github.com/coinpaprika/dexpaprika-mcp) for DEX data across 35 chains, [coinpaprika-mcp](https://github.com/coinpaprika/coinpaprika-mcp) for market data on 12,000+ coins
- Command line: [dexpaprika-cli](https://github.com/coinpaprika/dexpaprika-cli), [coinpaprika-cli](https://github.com/coinpaprika/coinpaprika-cli)
- DexPaprika SDKs: [Python](https://github.com/coinpaprika/dexpaprika-sdk-python), [TypeScript](https://github.com/coinpaprika/dexpaprika-sdk-ts), [Go](https://github.com/coinpaprika/dexpaprika-sdk-go), [PHP](https://github.com/coinpaprika/dexpaprika-sdk-php), [Rust](https://github.com/coinpaprika/dexpaprika-sdk-rust)
- CoinPaprika clients: [Node.js](https://github.com/coinpaprika/coinpaprika-api-nodejs-client), [Python](https://github.com/coinpaprika/coinpaprika-api-python-client), [Go](https://github.com/coinpaprika/coinpaprika-api-go-client), [Swift](https://github.com/coinpaprika/coinpaprika-api-swift-client), Kotlin, [PHP](https://github.com/coinpaprika/coinpaprika-api-php-client)
- [Claude Code skills](https://github.com/coinpaprika/skills) for both APIs

If this project saves you time, a star on GitHub helps other developers find it.

## License

CoinpaprikaAPI is available under the MIT license. See the LICENSE file for more info.
