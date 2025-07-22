import { useEffect, useState } from "react";
import { 
    APIProvider,
    Map,
    InfoWindow
} from "@vis.gl/react-google-maps"
import { useApiIsLoaded } from "@vis.gl/react-google-maps";
import Markers from "./Markers";



function GoogleMap({libraries}) {
    const defaultPosition = { lat: 12, lng: 45 };
    const [open, setOpen] = useState(false);
    const [currentPosition, setCurrentPosition] = useState(defaultPosition);
    const { isLoaded } = useApiIsLoaded({
        googleMapsApiKey: process.env.GOOGLE_MAPS_API_KEY,
        libraries: libraries || []
    });

    useEffect(() => {
        if (navigator.geolocation) {
            navigator.geolocation.getCurrentPosition(
            (position) => {
                setCurrentPosition({
                    lat: position.coords.latitude,
                    lng: position.coords.longitude
                })

            },
            (error) => {
                console.error("Error getting location:", error);
            }, 
                {
                    enableHighAccuracy: true,
                    timeout: 5000,
                    maximumAge: 0
                });
            }
    }, []);

    return isLoaded ? (
        <APIProvider apiKey={process.env.GOOGLE_MAPS_API_KEY}>
            <div style={{height: "50vh", width: "100%"}}>
                <Map zoom={10} center={currentPosition || defaultPosition} mapId={process.env.GOOGLE_MAPS_MAP_ID}>
                    <Markers libraries={[]}/>


                    {open && (
                        <InfoWindow position={currentPosition } onCloseClick={() => setOpen(false)}>
                            <p>Information window</p>
                        </InfoWindow>)}

                </Map>
            </div>
        </APIProvider>
    ) : (
        <p>Map Loading</p>
    )
 }

 export default GoogleMap;
