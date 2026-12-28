const $ = s => document.querySelector(s);
const pagina = document.body.dataset.pagina;
const form = $('#form');
const moeda = v => Number(v).toLocaleString('pt-BR', { style: 'currency', currency: 'BRL' });
const avisar = texto => $('#msg').textContent = texto;
const tentar = fn => async (...a) => { try { await fn(...a); } catch (e) { avisar(e.message); } };
const dados = () => Object.fromEntries(new FormData(form));

function tabela(titulos, linhas) {
  const t = $('table');
  t.replaceChildren();
  [titulos, ...linhas].forEach(linha => {
    const tr = t.insertRow();
    linha.forEach(valor => tr.insertCell().append(valor));
  });
}
function botao(texto, acao) {
  const b = document.createElement('button');
  b.type = 'button';
  b.textContent = texto;
  b.onclick = tentar(acao);
  return b;
}
const opcoes = (nome, lista, rotulo) =>
  form.elements[nome].replaceChildren(...lista.map(i => new Option(rotulo(i), i.id)));

async function crud(recurso, titulos, colunas, preencher) {
  let editando = null;
  form.onreset = () => editando = null;
  const carregar = async () => tabela([...titulos, 'Ações'], (await api('GET', recurso)).map(i => {
    const acoes = document.createElement('span');
    acoes.append(botao('Editar', () => { editando = i.id; preencher(i); }),
      botao('Excluir', async () => {
        if (!confirm('Excluir ' + i.nome + '?')) return;
        await api('DELETE', recurso + '/' + i.id);
        form.reset();
        await carregar();
      }));
    return [...colunas(i), acoes];
  }));
  form.onsubmit = tentar(async e => {
    e.preventDefault();
    await api(editando ? 'PUT' : 'POST', editando ? recurso + '/' + editando : recurso, dados());
    form.reset();
    avisar('Salvo!');
    await carregar();
  });
  await carregar();
}

const paginas = {
  index() {
    form.onsubmit = tentar(async e => {
      e.preventDefault();
      await api('POST', 'login', dados());
      location.href = 'menu.html';
    });
  },
  menu() {
    $('#sair').onclick = tentar(async () => { await api('POST', 'logout'); location.href = 'index.html'; });
  },
  async produtos() {
    opcoes('idCategoria', await api('GET', 'categorias'), c => c.nome);
    await crud('produtos', ['Nome', 'Preço', 'Categoria'],
      p => [p.nome, moeda(p.preco), p.categoria?.nome ?? '-'],
      p => { form.elements.nome.value = p.nome; form.elements.preco.value = p.preco;
             form.elements.idCategoria.value = p.categoria?.id ?? ''; });
  },
  async clientes() {
    await crud('clientes', ['Nome', 'Telefone'], c => [c.nome, c.telefone ?? ''],
      c => { form.elements.nome.value = c.nome; form.elements.telefone.value = c.telefone ?? ''; });
  },
  async pedidos() {
    const produtos = await api('GET', 'produtos');
    opcoes('idProduto', produtos, p => p.nome + ' - ' + moeda(p.preco));
    opcoes('idCliente', await api('GET', 'clientes'), c => c.nome);
    let itens = [];
    const mostrar = () => {
      tabela(['Produto', 'Qtd', 'Subtotal', ''], itens.map((i, n) =>
        [i.nome, i.quantidade, moeda(i.preco * i.quantidade), botao('Remover', () => { itens.splice(n, 1); mostrar(); })]));
      $('#total').textContent = 'Total: ' + moeda(itens.reduce((t, i) => t + i.preco * i.quantidade, 0));
    };
    $('#add').onclick = () => {
      const p = produtos.find(x => x.id == form.elements.idProduto.value);
      const quantidade = Number(form.elements.quantidade.value);
      if (!p || !Number.isInteger(quantidade) || quantidade < 1) return avisar('Informe produto e quantidade');
      itens.push({ idProduto: p.id, nome: p.nome, preco: p.preco, quantidade });
      mostrar();
    };
    form.onsubmit = tentar(async e => {
      e.preventDefault();
      if (!itens.length) return avisar('Adicione um item');
      const r = await api('POST', 'pedidos', { idCliente: form.elements.idCliente.value, itens });
      itens = [];
      mostrar();
      avisar('Pedido ' + r.id + ' salvo: ' + moeda(r.total));
    });
    mostrar();
  }
};
tentar(paginas[pagina])();
