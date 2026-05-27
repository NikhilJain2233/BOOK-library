async function signupUser(){
    const name = document.getElementById("name").value ;
    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;
    
      if(name === "" || email === "" || password === ""){

        alert("Please fill all fields");

        return;
      }




    const user = {name , email , password}

    try{

    const response = await fetch(
      "http://localhost:8080/auth/signup",
      {
        method:"POST",

        headers:{
          "Content-Type":"application/json"
        },

        body:JSON.stringify(user)
      }
    );

    const data = await response.json();

    alert(data.message);

    window.location.href = "login.html";

  }catch(error){

    console.log(error);

    alert("Signup failed");

  }


}