const bookContainer = document.querySelector(".book-row");

const searchInput = document.querySelector(".search-box input")

async function searchBook(){

    const querry = searchInput.value.trim();

    if(querry= ""){
        alert=("please enter the book name");
        return ;
    }


    try{
        showLoading();

        /*Call java backend */

        const response = await fetch(
            `http://localhost:8080/books/search?q=${querry}`

        );

        if(!response.ok){
            throw new.Error("Failed to Fetch books");
            
        }
    
        const books = await response.json();
        displayBooks(books);
        
    }catch(error){
        console.log(error);

        booksContainer.innerHtml =`<p style = "color :white">failed to load books</p>`;
    
        return ; 
    }

    


books.forEach(book=>{
    const card = document.querySelector("div");

    card.classList.add("book-card");

    card.innerHTML =`
    
    <img src ="${book.image}" alt="${book.title}">
    <p>${book.title}</p>

    <small style = "color:gray">
    ${book.author}
</small> 
    `;

    bookContainer.appendChile(card);

});


} 

searchInput.addEventListener("keypress", function(e){
    if(e.key === "Enter"){
        earchBooks();

    }
});

