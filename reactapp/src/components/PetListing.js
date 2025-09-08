import React, { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import { getPets } from "../utils/api";

function PetListing() {
  const [pets, setPets] = useState([]);
  const [filteredPets, setFilteredPets] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const [species, setSpecies] = useState("");
  const [status, setStatus] = useState("");

  useEffect(() => {
    async function fetchPets() {
      try {
        const data = await getPets();
        setPets(data);
        setFilteredPets(data);
      } catch (err) {
        setError("Failed to load pets");
      } finally {
        setLoading(false);
      }
    }
    fetchPets();
  }, []);

  useEffect(() => {
    let result = pets;
    if (species) {
      result = result.filter((p) => p.species === species);
    }
    if (status) {
      result = result.filter((p) => p.adoptionStatus === status);
    }
    setFilteredPets(result);
  }, [species, status, pets]);

  return (
    <div>
      <h2>Available Pets</h2>

      {/* ✅ Filters always in DOM */}
      <label>
        Species:
        <select
          data-testid="species-filter"
          value={species}
          onChange={(e) => setSpecies(e.target.value)}
        >
          <option value="">All</option>
          <option value="Dog">Dog</option>
          <option value="Cat">Cat</option>
        </select>
      </label>

      <label>
        Status:
        <select
          data-testid="status-filter"
          value={status}
          onChange={(e) => setStatus(e.target.value)}
        >
          <option value="">All</option>
          <option value="Available">Available</option>
          <option value="Adopted">Adopted</option>
        </select>
      </label>

      {/* ✅ Conditional messages */}
      {loading && <p>Loading pets...</p>}
      {error && <p>{error}</p>}
      {!loading && !error && filteredPets.length === 0 && <p>No pets found</p>}

      {/* ✅ Pet list only shown when available */}
      {!loading && !error && filteredPets.length > 0 && (
        <ul>
          {filteredPets.map((pet) => (
            <li key={pet.id}>
              <Link to={`/pets/${pet.id}`}>{pet.name}</Link> - {pet.species}
            </li>
          ))}
        </ul>
      )}
    </div>
  );
}

export default PetListing;