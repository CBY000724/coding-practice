'use strict';
// fetch로 댓글 영역만 갱신한다. 사용자 입력은 HTML로 삽입하지 않는다.
const section = document.getElementById('comments');
const endpoint = section.dataset.apiUrl;
const list = document.getElementById('comment-list');
const form = document.getElementById('comment-form');
const feedback = document.getElementById('feedback');
const csrfToken = document.querySelector('meta[name="csrf-token"]').content;
const csrfHeader = document.querySelector('meta[name="csrf-header"]').content;
let sorting = 'oldest';
let requestNumber = 0;
let mutating = false;

function node(tag, className, text) {
  const el = document.createElement(tag);
  if (className) el.className = className;
  if (text !== undefined) el.textContent = text;
  return el;
}
function notify(text, error = false) {
  feedback.textContent = text;
  feedback.className = error ? 'error' : '';
}
async function api(path = '', method = 'GET', data) {
  const headers = { 'Accept': 'application/json' };
  if (method !== 'GET') headers[csrfHeader] = csrfToken;
  if (data) headers['Content-Type'] = 'application/json';
  const res = await fetch(endpoint + path, {
    method, headers, credentials: 'same-origin', body: data ? JSON.stringify(data) : undefined
  });
  if (!res.ok) {
    const payload = await res.json().catch(() => ({}));
    throw new Error(payload.message || (res.status === 403 ? '세션이 만료되었을 수 있습니다. 페이지를 다시 열어 주세요.' : '요청에 실패했습니다. 잠시 후 다시 시도해 주세요.'));
  }
  return res.status === 204 ? null : res.json();
}
async function refresh() {
  const current = ++requestNumber;
  list.setAttribute('aria-busy', 'true');
  try {
    const comments = await api('?sort=' + sorting);
    if (current !== requestNumber) return;
    list.replaceChildren();
    if (!comments.length) list.append(node('p', 'muted', '첫 댓글을 남겨보세요.'));
    for (const comment of comments) list.append(render(comment));
    document.getElementById('comment-count').textContent = comments.length;
    document.getElementById('top-count').textContent = comments.length;
  } finally {
    if (current === requestNumber) list.setAttribute('aria-busy', 'false');
  }
}
function button(text, action) {
  const btn = node('button', '', text);
  btn.type = 'button';
  btn.addEventListener('click', action);
  return btn;
}
function render(comment) {
  const row = node('article', 'comment');
  const avatar = node('span', 'avatar', '●');
  avatar.setAttribute('aria-hidden', 'true');
  const body = node('div', 'comment-body');
  const meta = node('div', 'comment-meta');
  const controls = node('div', 'comment-buttons');
  const text = node('p', 'comment-text', comment.content);
  const edited = comment.updatedAt !== comment.createdAt;
  const stamp = node('p', 'muted', comment.createdAt.replace('T', ' ').slice(0, 16) + (edited ? ' · 수정됨' : ''));
  controls.append(button('수정', () => editComment(comment, row)), button('삭제', () => {
    if (!confirm('이 댓글을 삭제하시겠습니까?')) return;
    mutate(() => api('/' + comment.id, 'DELETE'), '댓글을 삭제했습니다.');
  }));
  meta.append(node('strong', '', comment.author), controls);
  body.append(meta, text, stamp);
  row.append(avatar, body);
  return row;
}
function editComment(comment, row) {
  if (mutating) return;
  const editor = node('form', 'comment-body');
  const label = node('label', '', '댓글 수정');
  const textarea = node('textarea');
  textarea.id = 'edit-' + comment.id;
  label.htmlFor = textarea.id;
  textarea.value = comment.content;
  textarea.maxLength = 1000;
  textarea.required = true;
  textarea.rows = 3;
  const actions = node('div', 'actions');
  const save = node('button', '', '저장');
  save.type = 'submit';
  actions.append(save, button('취소', () => row.replaceWith(render(comment))));
  editor.append(label, textarea, actions);
  row.replaceChildren(editor);
  textarea.focus();
  editor.addEventListener('submit', event => {
    event.preventDefault();
    if (!textarea.value.trim()) { notify('댓글을 입력하세요.', true); return; }
    mutate(() => api('/' + comment.id, 'PATCH', { content: textarea.value.trim() }), '댓글을 수정했습니다.');
  });
}
async function mutate(action, success, afterSave) {
  if (mutating) return;
  mutating = true;
  document.querySelectorAll('#comments button').forEach(b => b.disabled = true);
  try {
    await action();
    if (afterSave) afterSave();
    try { await refresh(); notify(success); }
    catch (_) { notify(success + ' 목록 갱신에 실패했습니다. 정렬 버튼을 눌러 다시 불러오세요.', true); }
  } catch (error) { notify(error.message || '서버에 연결할 수 없습니다.', true); }
  finally {
    mutating = false;
    document.querySelectorAll('#comments button').forEach(b => b.disabled = false);
  }
}
form.addEventListener('submit', event => {
  event.preventDefault();
  const author = form.elements.author.value.trim();
  const content = form.elements.content.value.trim();
  if (!author || !content) { notify('작성자와 댓글을 입력하세요.', true); return; }
  mutate(() => api('', 'POST', { author, content }), '댓글을 등록했습니다.', () => {
    form.elements.content.value = '';
    document.getElementById('char-count').textContent = '0 / 1000';
  });
});
form.elements.content.addEventListener('input', () => {
  document.getElementById('char-count').textContent = form.elements.content.value.length + ' / 1000';
});
document.querySelectorAll('[data-sort]').forEach(btn => btn.addEventListener('click', async () => {
  if (mutating) return;
  sorting = btn.dataset.sort;
  document.querySelectorAll('[data-sort]').forEach(b => b.setAttribute('aria-pressed', String(b === btn)));
  try { await refresh(); notify(''); } catch (error) { notify(error.message || '댓글을 불러오지 못했습니다.', true); }
}));
refresh().catch(error => notify(error.message || '댓글을 불러오지 못했습니다. 정렬 버튼으로 다시 시도하세요.', true));
