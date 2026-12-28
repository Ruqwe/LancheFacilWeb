// Etapa 9: chamadas ao back-end Spring.
async function api(metodo, caminho, corpo) {
  const r = await fetch('api/' + caminho, {
    method: metodo,
    headers: { 'Content-Type': 'application/json' },
    body: corpo && JSON.stringify(corpo)
  });
  const json = await r.json().catch(() => null);
  if (r.ok) return json;
  if (r.status === 401 && caminho !== 'login') location.href = 'index.html';
  throw new Error(json?.erro ?? (r.status === 403 ? 'Acesso negado' : 'Erro ' + r.status));
}
