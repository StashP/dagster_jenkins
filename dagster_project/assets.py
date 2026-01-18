import pandas as pd
from dagster import asset

@asset
def load_data():
    df = pd.read_csv("data.csv")  # your dataset
    return df

@asset
def process_data(load_data):
    return load_data.dropna()

@asset
def print_data(process_data):
    print(process_data.head())
