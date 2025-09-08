const BASE_URL = "https://8080-baeeebbfeeeff332947226adaaadfdebeafive.premiumproject.examly.io/api";

export async function getPets() {
  try {
    const res = await fetch(`${BASE_URL}/pets`);
    if (!res.ok) throw new Error("Failed to fetch pets");
    return await res.json();
  } catch (err) {
    throw err;
  }
}

export async function getPetById(id) {
  try {
    const res = await fetch(`${BASE_URL}/pets/${id}`);
    if (!res.ok) throw new Error("Failed to fetch pet details");
    return await res.json();
  } catch (err) {
    throw err;
  }
}