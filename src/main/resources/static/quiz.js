
window.onSpotifyWebPlaybackSDKReady = () => {
    const player = new Spotify.Player({
        name: "Quizify",
        getOAuthToken: async (callback) => {
            const response = await fetch("/api/token");
            const data = await response.json();
            callback(data.accessToken);
        },
        volume: 0.5
    });

    console.log(player);

    player.addListener("ready", ({ device_id }) => {
        console.log("Spelaren är redo, device_id", device_id);
    });

    const handleError = ({ message }) => {
        console.error("Spotify-fel:", message);
    };

    player.addListener("initialization_error", handleError);
    player.addListener("authentication_error", handleError);
    player.addListener("account_error", handleError);

    player.connect();
};