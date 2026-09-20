# Java Quantitative Backtester
## What this project is about 
Developed a object oriented financial backtesting engine in **Java** to parse past stock market data, 
computed parameterised indicators and simulate execution logic for algorithmic trading strategies.
## System Architecture & Features
* **Data Ingestion Module:** Parsed CSV (comma-separated values) such as historical market pricing datasets (`stock_data.csv`) 
using buffered input streams, allowing to handle row validation dynamically.
* Implements a parameterised Simple Moving Average calculation that features a dynamic summation loop adapted to scale with any window size.
## Implementation Details
* Developed using core object-oriented principles in Java.
* Utilised `ArrayList` dynamic data structures for time-series closing price management.
* * Implemented exception handling for file input/output streams.
## How to set up and execute 
1. **Clone the Repository:**
   ```bash
   git clone [https://github.com/angelinegurung-sudo/JavaBacktester.git](https://github.com/angelinegurung-sudo/JavaBacktester.git)
