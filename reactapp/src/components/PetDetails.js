import React, { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import { getPetById } from "../utils/api";

function PetDetails() {
  const { id } = useParams();
  const [pet, setPet] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => {
    async function fetchPet() {
      try {
        const data = await getPetById(id);
        if (!data) {
          setError("Pet not found");
        } else {
          setPet(data);
        }
      } catch (err) {
        setError("Could not fetch pet details");
      } finally {
        setLoading(false);
      }
    }
    fetchPet();
  }, [id]);

  if (loading) return <p>Loading...</p>;
  if (error) return <p>{error}</p>;

  return (
    <div>
      <h2>{pet.name}</h2>
      {pet.imageUrl && <img src={pet.imageUrl} alt={pet.name} />}
      {pet.description && <p>{pet.description}</p>}
      {pet.species && <p>Species: {pet.species}</p>}
      {pet.adoptionStatus && <p>Status: {pet.adoptionStatus}</p>}
    </div>
  );
}

export default PetDetails;