import pandas as pd 
import numpy as np
from sklearn.metrics import mean_absolute_error, mean_squared_error, r2_score
from sklearn.model_selection import train_test_split
from sklearn.preprocessing import StandardScaler
from sklearn.linear_model import LinearRegression

with open("encrypted.txt", "r") as file:
    tokens = file.read().split()

rows = []
for i in range(0, len(tokens) - 2, 3):
    row = [tokens[i], tokens[i + 1], tokens[i + 2]]
    rows.append(row)

df = pd.DataFrame(rows, columns=["weekly_workout_hours", "equipment_quality", "health_index"])

df.to_csv("gym_health_data.csv", index=False)

df = pd.read_csv("gym_health_data.csv")

df = df.apply(pd.to_numeric, errors='coerce')

df = df.clip(lower=0, upper=30)

df = df.fillna(df.median(numeric_only=True))

X = df[["weekly_workout_hours", "equipment_quality"]]
y = df["health_index"]

X_train, X_valid, y_train, y_valid = train_test_split(X, y, test_size=0.20, random_state=1)

scaler = StandardScaler()
X_train_scaled = scaler.fit_transform(X_train)
X_valid_scaled = scaler.transform(X_valid)

model = LinearRegression()
model.fit(X_train_scaled, y_train)

predictions = model.predict(X_valid_scaled)

mae = mean_absolute_error(y_valid, predictions)
rmse = np.sqrt(mean_squared_error(y_valid, predictions))
r2 = r2_score(y_valid, predictions)

print(f"Mean Absolute Error (MAE): {mae:.2f}")
print(f"Root Mean Squared Error (RMSE): {rmse:.2f}")
print(f"R-squared (R2): {r2:.2f}")