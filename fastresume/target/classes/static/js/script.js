// scripts.js - small helpers (dark mode)
(function(){
  const btnId = 'darkToggleBtn';
  const body = document.body;

  // restore
  const saved = localStorage.getItem('fastresume-theme');
  if(saved === 'light') body.classList.add('light');

  // add toggle button dynamically (if header exists)
  const header = document.querySelector('.header');
  if(header){
    const btn = document.createElement('button');
    btn.id = btnId;
    btn.className = 'toggle';
    btn.title = 'Toggle light/dark';
    btn.innerHTML = '🌗';
    btn.addEventListener('click', () => {
      body.classList.toggle('light');
      localStorage.setItem('fastresume-theme', body.classList.contains('light') ? 'light' : 'dark');
    });
    const controls = header.querySelector('.controls') || header;
    controls.appendChild(btn);
  }
})();
