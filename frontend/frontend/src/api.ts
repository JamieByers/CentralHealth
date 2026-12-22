
export async function getData(endpoint: string) {
    let url = `/api/${endpoint}`;
    let response = await fetch(url);

    if (!response.ok) {
        throw new Error(`HTTP error! status: ${response.status}`);
    }

    let data = await response.json();

    return data;

}
