import { useEffect, useState } from "react";
import { 
    Map,
    AdvancedMarker
} from "@vis.gl/react-google-maps"
import Markers from "./Markers";



function GoogleMap({libraries}) {
    const defaultPosition = { lat: 40.7128, lng: -74.0060 };
    const [currentPosition, setCurrentPosition] = useState(defaultPosition);
    const [cameraProps, setCameraProps] = useState({
        center: { lat:currentPosition.lat, lng: currentPosition.lng },
        zoom: 5,
    });
//     const libraries = [
//   {
//     libraryId: "1",
//     name: "Central Library",
//     address: "100 Main St, Springfield",
//     latitude: 40.7128,
//     longitude: -74.0060,
//   },
//   {
//     libraryId: "2",
//     name: "Westside Branch",
//     address: "200 West Ave, Springfield",
//     latitude: 40.7138,
//     longitude: -74.0160,
//   },
//   {
//     libraryId: "3",
//     name: "Eastside Branch",
//     address: "300 East Ave, Springfield",
//     latitude: 40.7148,
//     longitude: -74.0260,
//   }
// ];


    useEffect(() => {
        if (navigator.geolocation) {
            navigator.geolocation.getCurrentPosition(
            (position) => {
                setCurrentPosition({
                    lat: position.coords.latitude,
                    lng: position.coords.longitude
                })
                setCameraProps({
                    center: {
                        lat: position.coords.latitude,
                        lng: position.coords.longitude
                    },
                    zoom: 10,
                });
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



    return (
            <div style={{height: "35vh", width: "100%"}}>
                <Map 
                defaultZoom={10} 
                center={cameraProps.center} 
                mapId={process.env.REACT_APP_GOOGLE_MAPS_MAP_ID}
                onCameraChanged={(ev) => 
                    console.log('camera changed:', ev.detail.center, 'zoom:', ev.detail.zoom)
                }
                options={{ gestureHandling: 'greedy' }} 
                onBoundsChanged={(event) => {
                    setCameraProps({
                        center: event.detail.center,
                        zoom: event.detail.zoom,
                    });
                }}
                >   
                    <Markers libraries={libraries}/>
                    <AdvancedMarker position={currentPosition} />

                </Map>
            </div>
    )
 }

 export default GoogleMap;
