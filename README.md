# CoffeeApp

A coffee ordering app for Android, built with Kotlin and Jetpack Compose. Pick a coffee, choose a size, add it to your cart and get a receipt with Quebec taxes calculated.

## Screenshots

| Home | Cart | Receipt |
|------|------|---------|
| <img width="250" alt="Home screen" src="https://github.com/user-attachments/assets/f3b81512-18de-459e-a0ae-bd73ab1866a7" /> | <img width="250" alt="Cart screen" src="https://github.com/user-attachments/assets/355b4742-be82-4dda-b8bf-c90e2b70d55b" /> | <img width="250" alt="Receipt screen" src="https://github.com/user-attachments/assets/eaab30c2-74a9-40b6-a6c8-478ad6afa748" /> |

## Features

- Browse four coffees (Espresso, Latte, Cappuccino, Americano) in a swipeable carousel
- Choose a size, with the price updating instantly
- Add items to a cart, change quantities and see the total in real time
- Automatic TPS (5 %) and TVQ (9.975 %) calculation
- Receipt screen with order number, date and a full price breakdown

## Tech stack

- Kotlin
- Jetpack Compose with Material 3
- Navigation Compose
- Custom theme with the Bodoni Moda and Inter fonts

## Project structure

```
app/src/main/java/com/adamdrabo/coffee/
├── data/   Models (coffee, size, cart item, receipt), cart logic and receipt history
├── ui/     Screens, reusable components and theme
└── MainActivity.kt
```

The cart and the receipt history are singletons that hold their state in memory. Each screen is built from small reusable components.

## Run the project

1. Clone the repository:
   ```
   git clone https://github.com/adamdrabo/Coffee.git
   ```
2. Open the folder in Android Studio.
3. Wait for the Gradle sync to finish.
4. Run the app on an emulator or a connected device.

## Limitations

- Orders are not saved: the cart and the receipt history are lost when the app is closed.
- Payment is simulated. No real transaction is made.
