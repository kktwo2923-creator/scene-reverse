// sub_338810 at 0x338810, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_338810()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_50 = x30;
    stack_8 = x29;
    stack_58 = x0;
    stack_60 = x1;
    x4 = *(void*)(x28 + 0x30);
    x4 = *(void*)(x4);
    if (x28 != x4) {
        x27 = *(void*)(x0);
        x2 = 0x20;
        sub_368cd0(1, x0 + 0x188, x2, x2);
    }
    x0 += 0x5a0;
    sub_30b8d0();
    x0 = stack_60;
    if (((x0 >> 63) & 1) != 0) {
        x0 = sub_3387a0();
        x1 = stack_58;
        *(void*)(x1 + 0xe8) = x0;
    } else {
        x1 = stack_58;
        *(void*)(x1 + 0xe8) = x0;
    }
    x0 += 0xe60;
    x0 = sub_30e0a0();
    sub_362510(x0, stack_58);
    x0 = stack_58;
    x27 = *(void*)(x0);
    w1 = *(uint64_t*)0x6e5aa0;
    if (w1 != 0) {
        sub_36bbd0(x0, *(void*)(x0 + 0x718));
        x2 = stack_40;
        *(void*)(x25)[0] = x2; *(void*)(x25)[1] = x1;
    } else {
        x2 = stack_40;
    }
    sub_347290(x0, x1, x2);
    sub_340ab0(0x8000);
    w1 = *(uint64_t*)0x6e5aa0;
    if (w1 != 0) {
        x1 = stack_58;
        x0 = sub_36bbd0(x0, x1, *(void*)(x1 + 0x48));
        *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x2;
    } else {
        x1 = stack_58;
    }
    *(void*)(x1 + 0x48) = x0;
    x27 = *(void*)(x0);
    w2 = *(uint64_t*)0x6e5aa0;
    if (w2 != 0) {
        sub_36bbd0(x0, x1, *(void*)(x0 + 0x30));
        *(void*)(x25)[0] = x1; *(void*)(x25)[1] = x2;
    }
    *(void*)(x0 + 0x30) = x1;
    x2 = *(void*)(x1 + 0x48);
    if (x2 != 0) {
        x3 = *(void*)(x2);
        x3 += 0x3a0;
        *(void*)(x2 + 0x18) = x3;
    }
    x2 = *(uint64_t*)0x6b8b78;
    w3 = *(uint64_t*)0x6e5aa0;
    if (w3 != 0) {
        sub_36bbd0(x0, x1, x2, *(void*)(x1 + 0x160));
        *(void*)(x25)[0] = x2; *(void*)(x25)[1] = x3;
    }
    *(void*)(x1 + 0x160) = x2;
    w2 = *(uint64_t*)0x6e5aa0;
    if (((w2 >> 0) & 1) != 0) {
        x0 += 0xb78;
        sub_362490();
        x1 = stack_58;
    }
    x2 += 0xb78;
    x0 += 0x5a0;
    sub_30bda0(x0, x1);
    w1 = *(uint64_t*)0x697346;
    if (((w1 >> 0) & 1) != 0) {
        x0 += 0x5c0;
        sub_30e0a0();
        w1 = *(uint64_t*)0x6e5aa0;
        if (w1 != 0) {
            x3 = stack_58;
            x0 = sub_36bbd0(x0, x1, x2, x3, *(void*)(x3 + 0x150));
            *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x4;
        } else {
            x3 = stack_58;
        }
        *(void*)(x3 + 0x150) = x0;
    } else {
        x3 = stack_58;
    }
    x4 = *(uint64_t*)0x6e6104;
    if (w4 != 0) {
        x3 = x4 + 7;
        __asm("sxtw x2, w3");
        stack_38 = x2;
        x0 += 0x320;
        sub_366de0(x0, x2);
        x3 = stack_38;
        x4 = stack_58;
        x27 = x4 + 0x2e8;
        *(void*)(x27)[0] = x3; *(void*)(x27)[1] = x3;
        w3 = *(uint64_t*)0x6e5aa0;
        if (w3 != 0) {
            x0 = sub_36bbd0(x0, x1, x2, *(void*)(x4 + 0x2e0));
            *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x3;
        }
        *(void*)(x4 + 0x2e0) = x0;
        x3 = *(uint64_t*)0x6e6104;
        x3 += 7;
        __asm("sxtw x2, w3");
        stack_30 = x2;
        x0 += 0x320;
        sub_366de0(x0, x2);
        x3 = stack_30;
        x4 = stack_58;
        x27 = x4 + 0x2b8;
        *(void*)(x27)[0] = x3; *(void*)(x27)[1] = x3;
        w3 = *(uint64_t*)0x6e5aa0;
        if (w3 != 0) {
            x0 = sub_36bbd0(x0, *(void*)(x4 + 0x2b0));
            *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x1;
        }
        *(void*)(x4 + 0x2b0) = x0;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

