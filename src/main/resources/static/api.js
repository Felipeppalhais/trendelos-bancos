// Ligação do site com o backend Trendelos.
// - Backend junto com o site (mesmo endereço): deixe API_BASE vazio.
// - Site no Netlify e backend em outro endereço: coloque a URL, ex.: 'https://trendelos.onrender.com'
const API_BASE = '';

// Envia a inscrição. Nunca lança erro: devolve { ok, conflito, erro }.
// Se o backend estiver fora do ar (ex.: site sozinho no Netlify), o site segue em modo demonstração.
async function enviarInscricao(dados) {
  try {
    const controle = new AbortController();
    const tempo = setTimeout(() => controle.abort(), 6000);
    const resp = await fetch(API_BASE + '/api/inscricoes', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(dados),
      signal: controle.signal
    });
    clearTimeout(tempo);
    if (resp.ok) return { ok: true };
    let corpo = {};
    try { corpo = await resp.json(); } catch (e) {}
    return { ok: false, conflito: resp.status === 409, erro: corpo.erro || '' };
  } catch (e) {
    console.warn('Backend indisponível, seguindo em modo demonstração.', e);
    return { ok: false, conflito: false, erro: '' };
  }
}
