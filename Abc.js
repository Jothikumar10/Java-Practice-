fetch('https://dummyjson.com/products')
  .then(response => response.json())
  .then(data => {
    console.log(data);

    document.getElementById('products-list').innerHTML =
      data.products
        .map(product => `<div>${product.title}</div>
            <div>${product.description}</div>
            <div>${product.price}</div>
            <div>${product.brand}</div>
            <div>${product.category}</div>
            <div><img src="${product.thumbnail}" alt="${product.title}" /></div>`)
        .join('');
  })
  .catch(error => console.error('Error fetching products:', error));