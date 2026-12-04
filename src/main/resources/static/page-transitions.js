document.documentElement.classList.add('page-transitions-ready');

const welcomeScreen = document.getElementById('welcome-screen');
const enterSiteButton = document.getElementById('enter-site');

if (welcomeScreen && enterSiteButton) {
  enterSiteButton.addEventListener('click', () => {
    welcomeScreen.classList.add('is-opening');
    document.body.classList.remove('welcome-active');

    const destination = enterSiteButton.dataset.target;

    window.setTimeout(() => {
      if (destination) {
        window.location.href = destination;
      } else {
        welcomeScreen.remove();
      }
    }, 650);
  });
}

if (!window.matchMedia('(prefers-reduced-motion: reduce)').matches) {
  document.querySelectorAll('a[href]').forEach((link) => {
    link.addEventListener('click', (event) => {
      const href = link.getAttribute('href');
      if (!href || href === '#' || link.target === '_blank' || event.defaultPrevented) return;

      let destino;
      try {
        destino = new URL(href, window.location.href);
      } catch (_) {
        return;
      }

      if (destino.origin !== window.location.origin) return;

      event.preventDefault();
      document.body.classList.add('page-leaving');

      window.setTimeout(() => {
        window.location.href = destino.href;
      }, 220);
    });
  });
}
