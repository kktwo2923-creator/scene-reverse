// sub_369340 at 0x369340, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_369340()
{
    x0 = &sub_3699d0;
    x0 += 8;
    *(void*)(x28 + 0x40) = x0;
    x0 = sp;
    *(void*)(x28 + 0x38) = x0;
    *(void*)(x28 + 0x60) = x29;
    *(void*)(x28 + 0x58) = xzr;
    x0 = *(void*)(x28 + 0x50);
    if (x0 != 0) {
        sub_36bb90();
    }
    return x0;
}

