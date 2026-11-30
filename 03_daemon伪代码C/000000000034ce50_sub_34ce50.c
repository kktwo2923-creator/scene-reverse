// sub_34ce50 at 0x34ce50, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34ce50()
{
    stack_40 = x30;
    stack_8 = x29;
    x0 = *(void*)(x28 + 0x30);
    w1 = *(void*)(x0 + 0x116);
    if (((w1 >> 0) & 1) != 0) {
        x27 += 0x6b8;
        x0 = *(void*)(x27)[0]; x1 = *(void*)(x27)[1];
        stack_20[0] = x0; stack_20[1] = x1;
        stack_30 = xzr;
        x0 = sp + 0x20;
        stack_8[0] = x0; stack_8[1] = xzr;
        sub_36ccc0();
    } else {
        x1 = *(void*)(x0 + 0x48)[0]; x2 = *(void*)(x0 + 0x48)[1];
        x3 = *(void*)(x0 + 0x58);
        *(void*)(x1)[0] = x2; *(void*)(x1)[1] = x3;
        x2 = *(void*)(x0 + 0x60);
        *(void*)(x1 + 16) = x2;
        x2 = *(void*)(x0 + 0x68);
        *(void*)(x1 + 0x18) = x2;
        x0 = *(void*)(x0 + 0x70);
        *(void*)(x1 + 0x80) = x0;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

