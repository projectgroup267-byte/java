import streamlit as st
import pandas as pd

# Page title
st.title("Online Clothes Shopping")

# Load CSV database
@st.cache_data
def load_data():
    return pd.read_csv("clothes_names_100.csv")

df = load_data()

st.subheader("Available Clothes")

# Display table
st.dataframe(df, use_container_width=True)

# Cart logic
if "total" not in st.session_state:
    st.session_state.total = 0.0

if "cart" not in st.session_state:
    st.session_state.cart = []

# Select cloth by ID
cloth_id = st.number_input(
    "Enter Cloth ID to add to cart",
    min_value=1,
    max_value=int(df["id"].max()),
    step=1
)

if st.button("Add to Cart"):
    selected = df[df["id"] == cloth_id]
    if not selected.empty:
        name = selected.iloc[0]["name"]
        price = selected.iloc[0]["price"]
        st.session_state.cart.append((name, price))
        st.session_state.total += price
        st.success(f"{name} added to cart")

# Cart display
st.subheader("Cart Items")
if st.session_state.cart:
    for item in st.session_state.cart:
        st.write(f"{item[0]} — ₹{item[1]}")
else:
    st.write("Cart is empty")

# Checkout
st.subheader("Checkout")
st.write(f"**Total Amount: ₹{st.session_state.total}**")

if st.button("Checkout"):
    st.success("Thank you for shopping with us!")
    st.session_state.cart.clear()
    st.session_state.total = 0.0
