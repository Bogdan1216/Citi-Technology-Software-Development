import re
import pandas as pd
import matplotlib.pyplot as plt

java_output = """
Added data point: price=514.07, timestamp=2026-09-29T13:08:00.518436556Z
Added data point: price=514.07, timestamp=2026-09-29T13:08:15.724428518Z
Added data point: price=514.07, timestamp=2026-09-29T13:08:30.970620833Z
Added data point: price=514.07, timestamp=2026-09-29T13:08:46.196763489Z
Added data point: price=514.07, timestamp=2026-09-29T13:09:01.418226388Z
Added data point: price=514.07, timestamp=2026-09-29T13:09:16.634995173Z
Added data point: price=514.07, timestamp=2026-09-29T13:09:31.872563381Z
Added data point: price=514.07, timestamp=2026-09-29T13:09:47.098629241Z
"""

# Extract price and timestamp
matches = re.findall(
    r"price=([0-9.]+), timestamp=([^\n]+)",
    java_output
)

# Convert to DataFrame
df = pd.DataFrame(matches, columns=["price", "timestamp"])

# Convert data types
df["price"] = df["price"].astype(float)
df["timestamp"] = pd.to_datetime(df["timestamp"])

print(df)

# Plot the data
plt.figure(figsize=(10, 5))
plt.plot(df["timestamp"], df["price"], marker="o")

plt.title("DIA Price Over Time")
plt.xlabel("Timestamp")
plt.ylabel("Price")

plt.xticks(rotation=45)
plt.tight_layout()
plt.show()