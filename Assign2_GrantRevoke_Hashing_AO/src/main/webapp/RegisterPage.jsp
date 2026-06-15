<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Registration Form</title>
</head>
<body>

    <h1>Registration Page</h1>

    <form action="<%=request.getContextPath()%>/RegisterServlet"
			method="post">

        <!-- User Name -->
        <label>User Name:</label>
        <input 
            type="text" 
            name="username" 
            pattern="[A-Za-z ]+" 
            required
        />


        <br><br>

        <!-- Password -->
        <label>Password:</label>
        <input 
            type="password" 
            name="password" 
            minlength="7" 
            maxlength="12" 
            required
        />
        <br><br>

		 <!-- Retype Password -->
        <label>ReType Password:</label>
        <input 
            type="password" 
            name="Rpassword" 
            minlength="7" 
            maxlength="12" 
            required
        />

 		<br><br>
  
          <!-- Mobile Number -->
        <label>Mobile Number:</label>
        <input 
            type="text" 
            name="mobile" 
            minlength="10" 
            maxlength="10" 
            required
        />

        <br><br>

        <!-- Email -->
        <label>Email:</label>
        <input 
            type="email" 
            name="email" 
            required
        />


 


       

        <br><br>

        <!-- Submit -->
        <input type="submit" value="Submit" />

    </form>

</body>
</html>