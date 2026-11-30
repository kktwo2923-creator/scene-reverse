// sub_369af0 at 0x369af0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_369af0(int64_t x3)
{
    x8 = *(void*)(x28 + 0x30);
    x4 = *(void*)(x8);
    x0 = sp;
    *(void*)(x28 + 0x38) = x0;
    *(void*)(x28 + 0x60) = x29;
    *(void*)(x28 + 0x40) = x30;
    *(void*)(x28 + 0x58) = x3;
    *(void*)(x28 + 0x50) = x26;
    if (x4 != x28) {
        x4 = *(void*)(x8 + 0x48);
        if (x4 != x28) {
            x0 = sp;
            *(void*)(x8 + 0x18) = x28;
            x28 = *(void*)(x8);
            sub_36ce40(x0, x1, x2, x3);
            x0 = *(void*)(x28 + 0x38);
            stack_10 = xzr;
            sub_36d410();
            __halt(); /* stops here */
        } else {
            sub_36d350();
            return sub_36bb90(); /* tail call */
        }
    } else {
        sub_36d340();
        return sub_36bb90(); /* tail call */
    }
}

