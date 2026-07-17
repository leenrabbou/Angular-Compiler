const productCard = document.querySelector('.product-card')
const imgEl = productCard.querySelector('img')
const nameEl = productCard.querySelector('.name')
const descEl = productCard.querySelector('.desc')
const sideBar = document.querySelector('.side-bar')
const mainTag = document.querySelector('.main-tag')
const container = document.querySelector('.container')
const btn = document.querySelector('.btn')
const dialogBackdrop = document.querySelector('.dialog-backdrop')
const dialogBox = document.querySelector('.dialog-box')
const inputName = document.querySelector('.input-name')
const inputImage = document.querySelector('.input-image')
const inputDescription = document.querySelector('.input-description')
const btnSave = document.querySelector('.btn-save')
const btnCancel = document.querySelector('.btn-cancel')
const state = {
showDialog: false,
newProduct: {name: '', image: '', desc: '', },
products: [
{
name: 'Wireless Bluetooth Headphones', image: '../assets/p.jpg', desc: 'Enjoy high-quality sound and noise cancellation...', 
},
{
name: 'Stainless Steel Water Bottle', image: '../assets/B0.jpg', desc: 'Keep your drinks cold for 24 hours...', 
},
{
name: 'Modern Desk Lamp', image: '../assets/Lapm3.jpg', desc: 'This energy-efficient lamp offers adjustable...', 
},
{
name: 'Smart Fitness Watch', image: '../assets/watch2.jpg', desc: 'Track your fitness goals, monitor heart rate...', 
},
{
name: 'Ceramic Coffee Mug', image: '../assets/mug.jpg', desc: 'Start your day right with this elegant...', 
},
],
selected: null,
};

function renderList() {
  sideBar.innerHTML = '';
  state.products.forEach((item, index) => {
    const li = document.createElement('li');
    li.dataset.idx = String(index);
    li.textContent = item.name || '';
    sideBar.appendChild(li);
  });
}
function renderProductCard() {
  if (!state.selected) {
    productCard.style.display = 'none';
    imgEl.removeAttribute('src');
    imgEl.setAttribute('alt', '');
    nameEl.textContent = '';
    descEl.textContent = '';
    return;
  }

  productCard.style.display = '';
  imgEl.setAttribute('src', state.selected.image || '');
  imgEl.setAttribute('alt', state.selected.name || '');
  nameEl.textContent = state.selected.name || '';
  descEl.textContent = state.selected.desc || '';
}
function renderDialog() {
  dialogBackdrop.style.display = state.showDialog ? '' : 'none';
  if (state.showDialog) {
  if (inputName)  inputName.value  = state.newProduct.name  || '';
  if (inputImage)   inputImage.value   = state.newProduct.image || '';
  if (inputDescription) inputDescription.value = state.newProduct.desc  || '';
  }
}
btn.addEventListener('click', () => {
  state.showDialog = true;
  renderDialog();
});

sideBar.addEventListener('click', (e) => {
  const li = e.target.closest('li[data-idx]');
  if (!li) return;
  const idx = Number(li.dataset.idx);
  state.selected = state.products[idx];
  renderProductCard();
});
inputName.addEventListener('input',  (e) => (state.newProduct.name  = e.target.value));
inputImage.addEventListener('input', (e) => (state.newProduct.image = e.target.value));
inputDescription.addEventListener('input',  (e) => (state.newProduct.desc  = e.target.value));

btnSave.addEventListener('click', () => {
  const p = state.newProduct;
  if (p.name && p.image && p.desc) {
    state.products.push({ name: p.name, image: p.image, desc: p.desc });

    state.newProduct = { name: '', image: '', desc: '' };
    state.showDialog = false;

    renderList();
    renderDialog();
  }
});
btnCancel.addEventListener('click', () => {
  state.showDialog = false;
  renderDialog();
});(function init() {
  renderProductCard();

  renderList();

  state.showDialog = false;
  renderDialog();
})();