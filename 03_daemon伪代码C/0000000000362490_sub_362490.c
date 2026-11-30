// sub_362490 at 0x362490, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_362490()
{
    stack_20 = x30;
    stack_8 = x29;
    x2 = *(void*)(x28 + 0x30);
    x2 = *(void*)(x2 + 0xd0);
    x27 = *(void*)(x2);
    x27 = x2 + 0x550;
    x27 += 0x2000;
    x3 = *(void*)(x27)[0]; x4 = *(void*)(x27)[1];
    x3 += 16;
    if (x4 < x3 /* unsigned */) {
        sub_330a60(x0, x1, x2);
        x0 = stack_28;
        x1 = stack_30;
        x2 = stack_10;
    }
    x3 = *(void*)(x2 + 0x2550);
    x4 = x3;
    x4 += 16;
    *(void*)(x2 + 0x2550) = x4;
    x0 = *(void*)(x0);
    *(void*)(x3) = x0;
    *(void*)(x3 + 8) = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

