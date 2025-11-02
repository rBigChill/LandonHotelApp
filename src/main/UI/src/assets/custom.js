// Fetch welcome and presentation data, then inject into DOM
(function () {
  function byId(id) { return document.getElementById(id); }

  function ensureContainers() {
    if (!byId('welcome-banner')) {
      const wb = document.createElement('div');
      wb.id = 'welcome-banner';
      document.body.insertBefore(wb, document.body.firstChild);
    }
    if (!byId('presentation-banner')) {
      const pb = document.createElement('div');
      pb.id = 'presentation-banner';
      pb.innerHTML = '<h3></h3><div class="times"></div>';
      const anchor = document.querySelector('app-root') || document.body.firstChild;
      document.body.insertBefore(pb, anchor);
    }
  }

  async function loadWelcome() {
    try {
      const resp = await fetch('/api/info/welcome');
      if (!resp.ok) return;
      const data = await resp.json();
      const wb = byId('welcome-banner');
      if (wb) {
        wb.textContent = `${data.english} | ${data.french}`;
      }
    } catch (e) {
      // no-op
    }
  }

  async function loadPresentation() {
    try {
      const resp = await fetch('/api/info/presentation');
      if (!resp.ok) return;
      const data = await resp.json();
      const pb = byId('presentation-banner');
      if (pb) {
        pb.querySelector('h3').textContent = 'Join us for an online live presentation held at the Landon Hotel';
        pb.querySelector('.times').textContent = `${data.date} at ${data.et} | ${data.mt} | ${data.utc}`;
      }
    } catch (e) {
      // no-op
    }
  }

  function start() {
    ensureContainers();
    loadWelcome();
    loadPresentation();
  }

  if (document.readyState === 'loading') {
    document.addEventListener('DOMContentLoaded', start);
  } else {
    start();
  }
})();

