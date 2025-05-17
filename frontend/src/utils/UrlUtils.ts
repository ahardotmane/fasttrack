export function encodeURLAplus(url) {
  const urlParts = url.split('/')
  if (urlParts.length == 0) return url
  const lastPart = urlParts.pop()
  const encodedLastPart = encodeURIComponent(decodeURIComponent(lastPart))
  urlParts.push(encodedLastPart)
  const encodedUrl = urlParts.join('/')
  return encodedUrl;
}