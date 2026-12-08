# Java Quantitative Backtester
## What this project is about 
Developed a financial backtesting engine in **Java** to parse past stock market data, 
computed parameterised indicators and simulate execution logic for a simple moving-average strategy.
## System Architecture & Features
* **Reading the data:** Parsed CSV (comma-separated values) such as a sample market pricing datasets (`stock_data.csv`) 
using buffered input streams, allowing to handle row validation dynamically.
* Implements a parameterised SMA (Simple Moving Average) calculation that features a dynamic summation loop adapted to scale with any window size.
## Implementation Details
* Utilised `ArrayList` dynamic data structures for time-series closing price management.
*  Implemented exception handling for file input/output streams. *

## Results:
* Strategy (buy when price goes above the 20 day SMA): £1,000,000 → £1,158,580 (about +15.86%)
* Buy-and-hold baseline: £1,000,000 → £1,282,914 (about +28.29%)
* The strategy underperformed buy-and-hold on this data, which is why the program now prints a baseline to compare against.

## How to set up and execute 
1. **Clone the Repository:**
   ```bash
   git clone [https://github.com/angelinegurung-sudo/JavaBacktester.git](https://github.com/angelinegurung-sudo/JavaBacktester.git)
