# Drone Fly BD — Google Play Store Submission Kit

## 1. Store Listing Text (English — Default)

* **App Name (12 / 30 chars):**
  `Drone Fly BD`

* **Short Description (78 / 80 chars):**
  `Authorized DJI drones, gimbals, accessories & enterprise solutions in BD.`

* **Full Description:**
  Drone Fly BD is the official shopping companion for drone pilots, content creators, and enterprise teams in Bangladesh. Explore consumer camera drones, handheld gimbals, wireless audio gear, accessories, and industrial aerial platforms with transparent BDT (৳) pricing and official warranty support.

  Key Features:
  • Complete DJI Lineup: Browse Mini, Neo, Air, Mavic, Avata FPV, Osmo, Ronin, Matrice, and Agras series.
  • Smart Search & Filters: Filter by category, stock status, brand, and BDT budget, or sort by price and offers.
  • Side-by-Side Comparison: Compare up to 3 drone models across camera sensor, flight time, transmission range, weight, battery, and warranty.
  • 36-Month EMI Estimator: Calculate monthly installments across up to 32 partner banks in Bangladesh.
  • Pre-Order & Enterprise Quotes: Reserve upcoming releases or submit corporate quotation requests for Matrice, Dock, and Agras fleets.
  • Bangladesh Drone Laws & GEO Zones: Stay informed on CAAB guidelines, flight safety zones, and buying guides.
  • Bilingual Interface: Switch effortlessly between English and বাংলা (Bangla), with Light and Dark mode support.
  • Direct Customer Support: Reach our Kuril Chowrasta, Dhaka showroom via Hotline (09617356923), WhatsApp, or Facebook Messenger.

* **Category:** Shopping
* **Website:** `https://www.droneflybd.com/`
* **Support Email:** *(Enter your official @droneflybd.com support email in Play Console)*

---

## 2. Store Listing Text (Bengali / বাংলা — Optional Localization)

* **App Name:** `Drone Fly BD`
* **Short Description (76 / 80 chars):**
  `বাংলাদেশে অথরাইজড ডিজেআই ড্রোন, গিম্বল ও এন্টারপ্রাইজ সলিউশন শপ।`

* **Full Description:**
  ড্রোন ফ্লাই বিডি হলো বাংলাদেশের কনটেন্ট ক্রিয়েটর, ফটোগ্রাফার এবং এন্টারপ্রাইজ গ্রাহকদের জন্য অফিসিয়াল ড্রোন ও ক্যামেরা গিয়ার শপিং অ্যাপ।

  প্রধান সুবিধাসমূহ:
  • মিনি, নিও, এয়ার, ম্যাভিক, অ্যাভাটা, ওসমো এবং ম্যাট্রিস/অ্যাগ্রাস সিরিজ ব্রাউজ করুন।
  • স্টক, বাজেট এবং ব্র্যান্ড অনুযায়ী ফিল্টার ও দ্রুত সার্চ।
  • একসাথে ৩টি ড্রোনের ক্যামেরা, ফ্লাইট টাইম ও রেঞ্জ তুলনা করার সুবিধা।
  • ৩২টি পর্যন্ত ব্যাংকের ক্রেডিট কার্ডে ৩৬ মাস পর্যন্ত ইএমআই হিসাব।
  • বাংলাদেশে ড্রোন ওড়ানোর সিএএবি (CAAB) নিয়মাবলী ও জিইও জোন গাইড।
  • বাংলা ও ইংরেজি ভাষা এবং লাইট/ডার্ক থিম সাপোর্ট।

---

## 3. Graphic Assets Prepared in `/play-store-assets/`

| Asset | File | Dimensions | Notes |
| :--- | :--- | :--- | :--- |
| High-Res App Icon | `play-store-assets/app_icon_512.png` | `512 × 512` PNG (24-bit, no alpha) | Ready for Play Console App Icon upload |
| Feature Graphic | `play-store-assets/feature_graphic_1024x500.png` | `1024 × 500` PNG (24-bit) | Ready for Play Console Feature Graphic upload |
| Phone & Tablet Screenshots | Capture from real device / emulator | `9:16` phone + `16:9` / tablet | Capture Home, Catalog, Product Detail, Compare, Cart, and Account |

---

## 4. Data Safety Declaration Guide (For Live Backend Release)

Complete in **Play Console → App content → Data safety** once your Laravel `/api/v1` and FCM are connected:

* **Does your app collect or share any of the required user data types?** `Yes`
* **Is all of the user data collected by your app encrypted in transit?** `Yes` (HTTPS enforced via `network_security_config.xml`)
* **Do you provide a way for users to request that their data is deleted?** `Yes` (Link your `https://www.droneflybd.com/delete-account` URL)

| Data Category | Data Type | Collected | Shared | Purpose |
| :--- | :--- | :--- | :--- | :--- |
| Personal info | Name, Email address, Phone number, Physical delivery address | Yes | Courier partner only for delivery | App functionality, Order fulfillment, Account management |
| Financial info | Purchase history / Order totals | Yes | Payment gateway (SSLCommerz / bKash / Nagad) | Payment processing & invoices |
| Device or other IDs | Firebase Cloud Messaging (FCM) device token *(when enabled)* | Yes | No | Push notifications (order updates, offers) |

---

## 5. Content Rating (IARC) Questionnaire Answers

* **Category:** Consumer / Utility / E-Commerce Storefront
* **Violence / Sexual Content / Profanity / Controlled Substances / Gambling:** `No`
* **User-Generated Content / Public Chat / Location Sharing:** `No`
* **Allows Purchasing Digital Goods vs. Physical Goods:** Physical hardware & accessories (exempt from Play Billing; uses SSLCommerz / bKash / Nagad / COD)
* **Expected Rating:** `Everyone` / `3+`

---

## 6. App Access Instructions for Google Play Reviewers

Select **"All or some functionality is restricted"** in **Play Console → App content → App access** once authentication is live, and provide:

* **Test Account Email:** *(Create a non-production or dedicated demo customer account in Laravel)*
* **Test Account Password:** *(Provide demo password with no SMS OTP blocker for Play reviewers)*
* **Testing Steps:**
  1. Launch app — Home, Categories, Search, Product Detail, EMI Estimator, and Comparison work without sign-in.
  2. Tap **Account → Sign In** and enter the demo reviewer credentials.
  3. Add a product to Cart and open **Checkout** to verify order summary and payment gateway handoff (use sandbox card details if testing in staging).

---

## 7. Ready-to-Publish Privacy Policy & Account Deletion Template

Host this policy at `https://www.droneflybd.com/privacy-policy` and `https://www.droneflybd.com/delete-account` (review with your legal counsel before publishing):

> **Privacy Policy — Drone Fly BD**
>
> Drone Fly BD ("we", "our") respects your privacy. When you use the Drone Fly BD Android app or website (`https://www.droneflybd.com/`), we collect only the information needed to manage your account and fulfill orders:
> 1. **Account & Order Information:** Name, email address, phone number, delivery district/address, and order history.
> 2. **Payments:** Card and Mobile Financial Service (SSLCommerz, bKash, Nagad) transactions are processed directly by licensed payment gateways; Drone Fly BD does not store your card PIN or CVV.
> 3. **Notifications:** If you allow notifications, a device push token is used solely to send order updates and product announcements.
> 4. **Data Security:** All communication between the Drone Fly BD app and our servers uses HTTPS encryption.
> 5. **Account & Data Deletion:** You may request account and personal data deletion anytime by visiting `https://www.droneflybd.com/delete-account` or contacting our hotline (`09617356923`) / showroom at Flat No. K-53, 2nd Floor (Opposite Jamuna Future Park), Kuril Chowrasta, Dhaka.
