# CryptoPrediction

A Jupyter notebook that trains a stacked LSTM network (Keras/TensorFlow) to predict the next-day closing price of a cryptocurrency (ETH-USD by default) from its previous 60 days of closing prices.

## What the notebook does

1. Downloads daily OHLCV price history from Yahoo Finance via `pandas_datareader` (from 2016-01-01 to today).
2. Scales the closing price to the range 0-1 with `MinMaxScaler`.
3. Builds training windows of 60 days -> next-day price.
4. Trains a 3-layer LSTM (50 units each, 0.2 dropout) with a dense output layer for 25 epochs (Adam, MSE loss).
5. Downloads data from 2020-01-01 onward as a test range, predicts it and plots predicted vs. actual prices.
6. Predicts the next day's price from the most recent window.

Change `crypto_currency`, `against_currency` and `prediction_days` in the notebook to try other pairs or window sizes.

## Requirements

- Python 3.8+
- Packages listed in [`requirements.txt`](requirements.txt)

## Setup and run

```bash
python -m venv .venv
source .venv/bin/activate        # Windows: .venv\Scripts\activate
pip install -r requirements.txt
jupyter notebook CryptoPrediction.ipynb
```

Then run all cells in order.

## Notes

- Yahoo Finance's data endpoint changes over time. If `web.DataReader(..., 'yahoo', ...)` fails, the data-download cells may need to be switched to another source such as `yfinance`.
- This is a learning project. Predictions from a price-history-only model are not financial advice.
