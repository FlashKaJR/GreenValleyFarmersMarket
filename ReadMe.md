# Green Valley Farmers Market (GVFM) Management System
**Team 6 – Green Valley Farmers Market (GVFM)**  
A web-based application designed to modernize and digitize the management of the Green Valley Farmers Market.  
The system supports administrators to manage zones/finances/stalls/advertisements.
It also supports vendor registration, stall booking, online/offline payments, and product advertising, while also offering customers a way to browse stalls, products, and event dates.

<br><br>

## Background

Green Valley Farmers Market (GVFM) was founded by **Emma Wilson in 2015** in Claremorris.  
Previously, GVFM relied entirely on paper-based management, which limited efficiency and scalability.  

This project introduces an **integrated IT system** to support:
- Administrators Management
- Vendor Management
- Stall Reservation & Payment
- Online Advertising of Products & Events
- Customer Engagement through Browsing

The design also considers **future expansion**, such as adding new market zones or stalls.

---
<br><br>

## Key Features

-  **Vendor registration and login**
  - Vendor registration and login
  - Vendor profile management
-  **Stall Reservations**
  - Book small, medium, or large stalls in different zones
  - Pay securely using **PayPal** integration or offline in the office.
-  **Product Listings**
  - Vendors can add/update products, descriptions, and prices
  - Customers can browse products and vendor stalls online
-  **Security & Roles**
  - Role-based access: vendors, management, and customers
  - Only authorized functions accessible per user group
-  **User-Friendly UI**
  - Consistent layout across pages
  - Intuitive navigation, clear messages, and feedback

---
<br><br>

## System Navigation

Any viewer of the website arrives at the home page from the start, there are video and image advertisements.
Below the advertisements, "Fresh Produce", "Artisan Goods", "Crafts and Demos" these current three zones are displayed.

<img src="./docs/demoScreenshots/homeAdvert.png" alt="home page" width="60%"/>
<img src="./docs/demoScreenshots/homeZone.png" alt="home page" width="60%"/>

To view the zone, user can click on the picture of the zone in interest, afterwards the user will be redirected to the list of stalls in that zone. On the left of the zone details page is the Zone's timetable.

<img src="./docs/demoScreenshots/zoneView.png" alt="View Zone" width="60%"/>

When a stall in interest is clicked, the page will be redirected to the stall page where the user can view all details including product list, time table, advertisement of that stall.

---
<br><br>
<br><br>

## Authentication

### Login 
An existing(registered) user can login with their email and password.A new(unregistered) user can type type in an email and password, if they aren't registered, login will give the "Login Failed" error message and then when the user clicks registration it will take them to the registration page. 

However, if an existing user clicks registration with their email and password filled in, the "User Exists" warning message will pop up. If a user leaves the email field blank, they will be met with the "Please enter your email." error message.

If a user leaves the password field blank, they will be met with the "Please enter your password." error message. If both fields are left blank, then both messages appear till the fields are correctly filled. 

A valid user must have a valid email format "example@example.com" and a valid password must consist of a minimum length of 6 and a Capital letter, small letter and numbers.

<img src="./docs/demoScreenshots/sign.png" alt="SignIn" width="300"/>

<br><br>

### Register
An unregistered user can register with their first name, last name, email address and password. 

<img src="./docs/demoScreenshots/register.png" alt="Register" width="300"/>

If the entered email address has already been registered on the system, the user is prompted with the message "Email already registered. Try another." and registration fails upon clicking the submit button. 

If the entered password length is 6 characters, the user is prompted with the error message "Password must be at least 6 characters." and registration fails upon clicking the submit button. 

If the entered password does not include at least one upper case character, one lower case character and one number, the user is prompted with the error message "Password must include upper and lower case letters and a digit." and registration fails upon clicking the submit button.
 
If the entered email address is in an invalid format (i.e not following the "john@email.com" format), the user is prompted with the error message "Please enter a valid email address."and registration fails upon clicking the submit button.

If any of the fields(i.e first name, last name, email address, password, confirm password) are empty, and the submit button is clicked, the user is prompted with the error message "Registration failed! Please fill in all fields." and registration fails.

<img src="./docs/demoScreenshots/registerError.png" alt="Register" width="300"/>

If the entered password does not match the confirm password, the user is prompted with the error message "Passwords do not match" and registration fails.

If the all fields on the form(i.e first name, last name, email address, password) are entered and valid, and the email address is a unique one, registration is successful upon clicking the submit button, and the user is prompted with the message "Registration successful! You can now log in." and then redirected to the login page.

The user is allowed to freely click the link to the login page at any point in time when on the registration page.
<br><br>

### Logout
When an existing user that is logged into their account, clicks on the logout button in the navigation bar, then they are brought to the login page.

---
<br><br>
<br><br>

## Admin Dashboard

After an Administrator is logged in, they are redirected to the Administrator Dashboard, here they can see a dashboard with statistics and a sidebar menu that navigates to the Zone Management, Finances Management, Stall Management and Advertisements Management.

<img src="./docs/demoScreenshots/adminDashboard.png" alt="adminDashboard" width="50%"/>

### Zone Management

Zones Management is managed in the Admin Dashboard Page, here you can view, create, update and delete zones.

<img src="./docs/demoScreenshots/zoneOption.png" alt="zone management" width="50%"/>


#### View Zones

Inside the Zone Management page, there is a Zone table, here you can see all the zones within the system.

The Zone will have 3 attributes, Name, Capacity and Number of Stalls.

Name is the Identifier for the zone, each one must be unique.

Capacity is the maximum amount of stall's the zone can have. New stall's will not be added once the capacity is reached.

Number of stalls is the current amount of stalls inside the zone.

<img src="./docs/demoScreenshots/adminDashboard.png" alt="Zone table" width="50%"/>

#### Add Zones
To add a new Zone to the System, right click the Zone table and select "Add".

A Dialog should appear titled Create Zone, with 2 inputs, Name and Capacity.

Enter in the Zone Name (Identifier) this must be unique or the stall will not be added.

Then enter the Zone's Stall Capacity, this is how much stalls the zone can have.

Once done, click "Create Zone", the table should update with the new Zone.


<img src="./docs/demoScreenshots/addZone.png" alt="Add zone" width="50%"/>

#### Update Zones
To update a Zone, first select the zone you want to update, failure to select a zone will produce an error.

Right click the table and select "Update"

A Dialog should appear titled Update Zone, with 2 inputs, Name and Capacity.

Enter the new attributes for your stall.

Once done, click "Update Zone", the table should update with the zone and it's new attributes.

<img src="./docs/demoScreenshots/updateZone.png" alt="Update zone" width="50%"/>


#### Update Zone Timetable
To update a zone's timetable, right click a zone on the zone table and select 'Timetable'.

A dialog will appear, here you must select the day of the week and then enter the new time bracket for that day.

If you want to close the zone for that day, enter one or both fields empty, this will set the zone as closed for the day.

When you are done, select 'Update Timetable', your changes should now be made.

<img src="./docs/demoScreenshots/zoneTimetable.png" alt="Update zone Timetable" width="50%"/>


#### Delete Zones
To delete a Zone, first select the zone you want to delete, failure to select a zone will produce an error.

Right click the table and select "Delete"

If there are no booked stalls within the Zone then the Zone will be deleted

If there is a booked stall within the Zone, you will get an error message warning you the zone cannot be deleted.

To delete a Zone with booked stalls inside, those stalls must first be removed manually in Stall management.

<img src="./docs/demoScreenshots/deleteZone.png" alt="Delete zone" width="50%"/>

<br><br>
<br><br>


### Finances

Revenue is automatically displayed for multiple periods of time (Week, Month, Half Year, Year, Total)
Table represents the most recent transactions, showing date, Vendor's Name, Stall size, Price, Payment type.


<img src="./docs/demoScreenshots/finances.png" alt="Finance Management" width="50%"/>


<br><br>
<br><br>

### Stall Management

Stalls are managed in the Stall Management Page, here you can view, create, update and delete stalls.

<img src="./docs/demoScreenshots/stallManage.png" alt="Stalls Management" width="50%"/>

#### View Stall
For view stalls in the stalls Management system, choose the zone from the drop down menu, then the table will be updated with the stalls from that zone.

The table has 5 columns, Stall Name, Size, Zone, Available Status and Price.
The default Stall name is none, after the stall is reserved, it will be assigned as vendor name. 

<img src="./docs/demoScreenshots/stallView.png" alt="Stalls Management" width="50%"/>

#### Add Stall
To create a new stall, select zone from the drop down menu first.
Right click the table.

Click the "Add" button beside.

Choose the stall size in the drop down menu.Save it. 

Once the new stall is created, the table will be updated as well.

Newly created stall has default stall name as "None", default available status as "Yes".
The default price for small size stall is 80.0, for medium size is 100.0, for large stall is 120.0.


<img src="./docs/demoScreenshots/addStall.png" alt="Add stall" width="50%"/>


#### Update Stall

To update a stall,select zone from the drop down menu first.
Right click the table.

Click the "Update" option at the second to last column.

Only the stall name and availability can be updated.

Once the stall is deleted, the view table will be updated as well.

<img src="./docs/demoScreenshots/updateStall.png" alt="Update stall" width="50%"/>


#### Remove Stall


Once the stall is deleted, the view table will be updated as well.

<img src="./docs/demoScreenshots/deleteStall.png" alt="Delete stall" width="50%"/>

<br><br>
<br><br>


### Advertisement Management
To manage advertisements on the system, you must first be logged in as an admin, then navigate to the Advertisement management page on the admin dashboard panel, where you can add or update advertisements there.

<img src="./docs/demoScreenshots/advertManage.png" alt="Advertisement Management" width="50%"/>

#### Add advertisements
When an existing user that is an admin is signed in and on the avert management page and clicks either the "Video Advertisement" or "Image Advertisement" button, suitable fields to add a video Advertisment or Image advertisement will appear. 

<img src="./docs/demoScreenshots/videoAdvert.png" alt="Advertisement adding" width="30%"/>

When the admin adds a valid title name, a valid description and a valid YouTube url. Then clicks the "add video  advertisement" button, the new advert is added to the table at the side and is also visible on the index page in the carousel. 

If the admin leaves the fields empty, then error messages are displayed and the advertisement is not added. When the admin adds a valid title name, a valid description and uploads a valid image file which is either a jpeg,jpg or png.

Then clicks the "add image advertisement" button, the new advert is added to the table at the side and is also visible on the index page in the carousel. If the admin leaves the fields empty, then error messages are displayed and the advertisement is not added.

<img src="./docs/demoScreenshots/addAdvert.png" alt="Advertisement adding" width="30%"/>


#### Update advertisements 
When an admin is on the advert management page and right clicks the on either the "Image advertisement Table" or the "Video advertisement Table" on the specific selected advertisement. 

Once the the fields are changed and you click the "Update" button. Then the selected advertisement is updated.  

<img src="./docs/demoScreenshots/updateAdvert.png" alt="Advertisement update" width="50%"/>

<br><br>
<br><br>

### User Management

#### View users

To manage users on the system, you must first be logged in as an admin, then navigate to the User management page on the admin dashboard panel, right click on a user and select either update or delete user.

<img src="./docs/demoScreenshots/userManage.png" alt="Users Management" width="50%"/>


#### Update users
If you want to update a user, you're allowed to fill in the user's first Name, last name and upgrade a vendor to admin status or downgrade an admin to a vendor status as long as the selected user you try to update isnt the currently logged in user. 

If the admin tries to update his own details, an error message saying "Cannot update currently logged in user details" is displayed as soon as the update button is clicked. 

If the admin updates any other user apart from himself, the changes take effect right away provided all details are filled in correctly(ie no blank spaces). If the admin upgrades a vendor to an admin status, all currently owned stalls by the vendor are freed up and available for other vendors to book immediately and the user now had admin privileges.

<img src="./docs/demoScreenshots/updateUser.png" alt="Update User" width="50%"/>


#### Delete users

If you want to delete a user, you're allowed to right click on the user and select the delete button provided the selected user is not the currently logged in user. 

If the user is the currently logged in admin, and the delete button is clicked after selecting his details, the user fails to delete, and a "cannot delete currently logged in user" message is displayed to the user.

 If the user is not the currently logged in user, the user is successfully deleted from the system and a "user successfully deleted" message is displayed. 
 
 Also, if the deleted user was a vendor, all stalls owned by this user are successfully freed up and available for booking by other vendors.
 
 <img src="./docs/demoScreenshots/deleteUser.png" alt="Delete User" width="50%"/>

---
<br><br>
<br><br>



## Vendor Dashboard
After an Vendor is logged in, they are redirected to the Vendor Dashboard, here they can see a dashboard with statistics such as:

Number of stalls, Products listed, Average Product Price, Minimum Product Price and Maximum Product Price.

Under the Statistics is a Carousel That lists their Stalls and the Stall's name. 

<img src="./docs/demoScreenshots/vendorDash.png" alt="Vendor dashboard" width="50%"/>


### Reserve Stall

A logged in Vendor user can reserve a stall by click the "Reserve a stall" button at the top left corner of the vendor dashboard, which then will be redirected to the stall reservation page.

<img src="./docs/demoScreenshots/reserveStall.png" alt="Stall Reservation" width="30%"/>

#### Reservation
A logged-in Vendor user can book stalls using a cart-based flow. The booking page shows the zone and size selectors on the left and a live “Your Cart” panel on the right. 

Users choose a Zone, then a Stall Size, then click “Add to Cart” to add that selection to the cart.

The cart lists each line with Zone, Size and Price, shows a running Total, and provides “Remove” to delete a single line or “Clear” to empty the cart.

<img src="./docs/demoScreenshots/chooseZone.png" alt="Stall Reservation" width="50%"/>

Cart Limits
The system prevents adding more items to the cart than are actually available in that zone/size. The “Add to Cart” button is disabled when:
- no Zone is selected, or
- no Stall Size is selected, or
- there are 0 stalls remaining for the selected Zone/Size.

If a user tries to add when capacity is exhausted, a message like “No more stalls of this size in Zone.” is shown and the Size selection resets.

Remaining Stock Labels
The Size dropdown can display live counts and prices in the labels, e.g., “Small (2 left) - 20.00”. These labels update when the user adds or removes items from the cart. When an item is removed from the cart, the size and button states refresh so the user can add it again if capacity allows.

<img src="./docs/demoScreenshots/chooseSize.png" alt="Stall Reservation" width="50%"/>

#### Checkout

Clicking “Go to Checkout” navigates to reservationDetails.xhtml where the cart is summarized in a table with Zone, Size, and Price. 
Vendor can choose pay by cash or Paypal.

<img src="./docs/demoScreenshots/checkOut.png" alt="Stall Payment" width="50%"/>


Checkout (Cash Payment)
The user selects “Cash Payment” to proceed. A success message is shown: “Please pay in person at the market office. An admin will confirm your reservation(s) and grant you access to your stall(s).” 

On cash selection, the requested stalls are allocated, marked unavailable, and flagged for admin review. The cart is cleared after successful confirmation. Wait for the admin to approve your purchase and then you can manage it afterwards.

<img src="./docs/demoScreenshots/cashPay.png" alt="Stall Payment" width="50%"/>

Checkout (PayPal)
The user selects “PayPal” to proceed. The system calculates the total and redirects the user to PayPal for payment authorization. 

<img src="./docs/demoScreenshots/paypal.png" alt="Stall Payment" width="50%"/>

After successful payment, the user is redirected back to the application, the requested stalls are allocated and marked unavailable. 

The cart is cleared after successful confirmation, and user is redirected to vendor management page where they can view all their stalls.

<img src="./docs/demoScreenshots/paypalConfirm.png" alt="Stall Payment" width="50%"/>

Single-Selection (Still Supported)
If the cart is empty, the original single-selection flow still works:
- Select Zone and Size, click Continue/Go to Details.
- The chosen stall is set as the selected stall and can be confirmed with “Cash Payment”.
Both flows navigate to reservationDetails.xhtml?faces-redirect=true. Resetting takes the user to stallReserve.xhtml?faces-redirect=true.
<br><br>

### Stall Management

A vendor can manage the products, advertisements, timetable and stall information in the chosen stall.

<img src="./docs/demoScreenshots/stall.png" alt="Stall Detail" width="50%"/>


#### Products Management 

##### Add Product 
Vendor is able to Add Product to the Stall When Vendor wants to add products to the stall and is logged in. 

If vendor is on the vendor dashboard page and clicks on the stall he wants to add the product. 

Clicks the Add Product button and fill in required fields and click on Submit Product button. 

The product is then added successfully to the stall. 


<img src="./docs/demoScreenshots/addProduct.png" alt="Add Product" width="50%"/>

 
##### Update Product 
Vendor is able to Edit Product Details in the Stall When Vendor wants to edit products to the stall and is logged in. 

If vendor is on th vendor dashboard page and clicks on the stall he wants to edit the product.

Clicks the Edit button and fill in required fields and click on Update Product button. 
 
The product is then updated successfully to the stall.
 
<img src="./docs/demoScreenshots/updateProduct.png" alt="Update Product" width="30%"/>
 
 
##### Delete Product 

Vendor is able to Delete Product in the Stall When Vendor wants to delete products to the stall and is logged in. 

If vendor is on th vendor dashboard page and clicks on the stall he wants to delete the product. 

Clicks the X button. The product is then deleted successfully.

<img src="./docs/demoScreenshots/deleteProduct.png" alt="Delete Product" width="30%"/>


#### Edit Details 

Vendor is able to edit stall details When Vendor wants to Add or change descrition, stall name, youtube video or upload stall image . 

If vendor is on the vendor dashboard page and clicks on the stall he wants to edit. 

Clicks the Edit details button and fill in the form and click on the update stall button. Then the stall details are updated.


<img src="./docs/demoScreenshots/updateStallDetail.png" alt="Update stall detail" width="30%"/>


#### Update Timetable 

As a loged in vendor, choose a stall that need to be managed.

To update a stall's timetable, click the button 'Edit Timetable' within the stall page.

A dialog will appear, here you must select the day of the week and then enter the new time bracket for that day.

If you want to close the stall for that day, enter one or both fields empty, this will set the stall as closed for the day.

When you are done, select 'Update Timetable', your changes should now be made.


<img src="./docs/demoScreenshots/updateTime.png" alt="Update stall timatable" width="30%"/>

---
<br><br>
<br><br>


## Tech Stack

- **Frontend / UI**: JavaServer Faces (JSF)
- **Backend**: Java Beans (managed beans for business logic)
- **Data Storage**: Temporary in-memory storage using ArrayList 
  (future versions may integrate a relational database such as MySQL)
- **Testing**: JUnit
- **Build Tool**: Maven
- **Server**: Apache Tomcat

---
<br><br>

## Future Enhancements

- Database integration (MySQL or PostgreSQL or MongoDB)
- REST API for mobile/web clients
- React framework for User interface
- Payment with Apple Pay/Stripe
  

<br><br>
<br><br>
