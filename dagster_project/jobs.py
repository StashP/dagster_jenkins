from dagster import job
from .assets import load_data, process_data, print_data

@job
def simple_pipeline():
    print_data(process_data(load_data()))
