// sub_33b560 at 0x33b560, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33b560()
{
    stack_30 = x30;
    stack_8 = x29;
    stack_20 = x28;
    x2 = *(void*)(x28 + 0x30);
    x2 = *(void*)(x2);
    if (x28 != x2) {
        sub_334430("", 0x17);
    }
    x0 = *(uint64_t*)0x6a6a10;
    if (x0 != 0) {
        x1 = stack_20;
        stack_8[0] = x0; stack_8[1] = x1;
        sub_36b920();
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

