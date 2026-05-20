<!DOCTYPE html>
<html>

<head>
    <title>Pokedex</title>

    <style>

        body{
            font-family: Arial;
            text-align:center;
            background:#f2f2f2;
        }

        input{
            padding:10px;
            width:200px;
        }

        button{
            padding:10px;
            cursor:pointer;
        }

        #result{
            margin-top:20px;
        }

        img{
            width:200px;
        }

    </style>
</head>

<body>

<h1>Pokedex</h1>

<input type="text"
       id="pokemonName"
       placeholder="Enter pokemon name">

<button onclick="searchPokemon()">
    Search
</button>

<div id="result"></div>

<script>

async function searchPokemon(){

    const name =
        document.getElementById("pokemonName").value;

    console.log(name);

    if(name === ""){

        alert("Please enter pokemon name");
        return;
    }

    try{

        const response =
            await fetch("/api/pokemon/" + name);

        const data =
            await response.json();

        if(data == null){

            document.getElementById("result").innerHTML =
                "<h2>Pokemon not found</h2>";

            return;
        }

        document.getElementById("result").innerHTML =

            "<h2>" + data.name + "</h2>" +

            "<img src='" + data.image + "'>" +

            "<p>Height : " + data.height + "</p>" +

            "<p>Weight : " + data.weight + "</p>";

    }catch(error){

        console.log(error);

        alert("Pokemon not found");
    }
}

</script>

</body>
</html>