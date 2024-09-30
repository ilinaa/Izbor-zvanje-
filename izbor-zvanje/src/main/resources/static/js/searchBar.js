function handlePopUpChange (modalName, isOpen)  {
    var modal = document.getElementById(modalName);
    isOpen ? modal.style.display = "block" : modal.style.display = "none";
}

// Reusable function for handling search box behavior
function setupSearchBox(inputBoxSelector, resultBoxSelector, listItemSelector, selectedIdInputSelector, searchFormSelector) {
    const resultBox = document.querySelector(resultBoxSelector);
    const inputBox = document.querySelector(inputBoxSelector);
    const listItems = document.querySelectorAll(listItemSelector);
    const selectedIdInput = document.querySelector(selectedIdInputSelector);
    const searchForm = document.getElementById(searchFormSelector);

    inputBox.addEventListener("click", function () {
        console.log("Input box clicked");
        resultBox.style.display = "block";
    });

    inputBox.addEventListener("input", function () {
        let input = inputBox.value.toLowerCase();
        console.log("Input value:", input);
        listItems.forEach(function (item) {
            if (item.textContent.toLowerCase().includes(input)) {
                item.style.display = "block";
            } else {
                item.style.display = "none";
            }
        });
    });

    listItems.forEach(function (item) {
        item.addEventListener("click", function () {
            console.log("Item clicked:", item.textContent);
            selectedIdInput.value = item.getAttribute("data-value");
            console.log("this is selected id input: " + selectedIdInput.value);

            if(searchFormSelector === 'search-form'){
                searchForm.submit();
            }
            else{
                inputBox.value = item.textContent;
                resultBox.style.display = "none";
            }
        });
    });

    document.addEventListener("click", function (event) {
        if (!event.target.closest(".search-box")) {
            resultBox.style.display = "none";
        }
    });
}

function searchTable() {

    let input = document.getElementById("searchInput").value.toUpperCase();
    let table = document.getElementById("criteriaTableBody");
    let rows = table.getElementsByTagName("tr");

    for (let i = 0; i < rows.length; i++) {
        let td = rows[i].getElementsByTagName("td")[0];
        if (td) {
            let txtValue = td.textContent || td.innerText;
            if (txtValue.toUpperCase().indexOf(input) > -1) {
                rows[i].style.display = "";
            } else {
                rows[i].style.display = "none";
            }
        }
    }
}