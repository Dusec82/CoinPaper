package app.coinpaper;

final class CoinPaperSettings {
    static final String PREFERENCES = "quotes";
    static final String KEY_ASSET = "asset";
    static final String KEY_RANGE = "range";
    static final String KEY_REFRESH = "refresh";

    static final Asset[] ASSETS = {
            new Asset("bitcoin", "BTC", "Bitcoin"),
            new Asset("ethereum", "ETH", "Ethereum"),
            new Asset("litecoin", "LTC", "Litecoin"),
            new Asset("solana", "SOL", "Solana")
    };

    static final TimeRange[] RANGES = {
            new TimeRange("1h", "ЧАС", 1, 60 * 60 * 1000L),
            new TimeRange("24h", "СУТКИ", 1, 24 * 60 * 60 * 1000L),
            new TimeRange("7d", "НЕДЕЛЯ", 7, 7 * 24 * 60 * 60 * 1000L)
    };

    static final RefreshMode[] REFRESH_MODES = {
            new RefreshMode("1m", 60 * 1000L),
            new RefreshMode("5m", 5 * 60 * 1000L),
            new RefreshMode("15m", 15 * 60 * 1000L),
            new RefreshMode("screen", 0L)
    };

    private CoinPaperSettings() {
    }

    static Asset assetById(String id) {
        for (Asset asset : ASSETS) {
            if (asset.id.equals(id)) {
                return asset;
            }
        }
        return ASSETS[0];
    }

    static TimeRange rangeByKey(String key) {
        for (TimeRange range : RANGES) {
            if (range.key.equals(key)) {
                return range;
            }
        }
        return RANGES[2];
    }

    static RefreshMode refreshByKey(String key) {
        for (RefreshMode mode : REFRESH_MODES) {
            if (mode.key.equals(key)) {
                return mode;
            }
        }
        return REFRESH_MODES[2];
    }

    static final class Asset {
        final String id;
        final String symbol;
        final String name;

        Asset(String id, String symbol, String name) {
            this.id = id;
            this.symbol = symbol;
            this.name = name;
        }
    }

    static final class TimeRange {
        final String key;
        final String label;
        final int days;
        final long durationMs;

        TimeRange(String key, String label, int days, long durationMs) {
            this.key = key;
            this.label = label;
            this.days = days;
            this.durationMs = durationMs;
        }
    }

    static final class RefreshMode {
        final String key;
        final long intervalMs;

        RefreshMode(String key, long intervalMs) {
            this.key = key;
            this.intervalMs = intervalMs;
        }
    }
}
