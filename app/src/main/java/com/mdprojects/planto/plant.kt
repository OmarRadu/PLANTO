package com.mdprojects.planto

import android.os.Parcel
import android.os.Parcelable

data class plant(val image: Int, val name: String, val customText: String) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readInt(),
        parcel.readString()!!,
        parcel.readString()!!
    )
    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeInt(image)
        parcel.writeString(name)
        parcel.writeString(customText)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<plant> {
        override fun createFromParcel(parcel: Parcel): plant {
            return plant(parcel)
        }

        override fun newArray(size: Int): Array<plant?> {
            return arrayOfNulls(size)
        }
    }
}
