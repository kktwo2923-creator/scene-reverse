// sub_333aa0 at 0x333aa0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_333aa0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    stack_10 = x28;
    x3 = stack_0;
    *(void*)(x0 + 0x18) = x3;
    x3 = sp + 0x20;
    w4 = *(uint64_t*)0x6e5aa0;
    if (w4 != 0) {
        sub_36bbd0(x0, x1, x2, x3, *(void*)(x0 + 0x20));
        *(void*)(x25)[0] = x3; *(void*)(x25)[1] = x4;
    }
    *(void*)(x0 + 0x20) = x3;
    w3 = *(void*)(x0 + 0x5b);
    if (((w3 >> 0) & 1) == 0) {
        x3 = stack_10;
        x4 = *(void*)(x3 + 0x20);
        w5 = *(uint64_t*)0x6e5aa0;
        if (w5 != 0) {
            x0 = sub_36bc10(x0, x1, x2, x3, x4, *(void*)(x0 + 16), *(void*)(x3 + 0x20), *(void*)(x0 + 0x38));
            *(void*)(x25)[0] = x4; *(void*)(x25)[1] = x5;
            *(void*)(x25 + 16)[0] = x0; *(void*)(x25 + 16)[1] = x6;
            *(void*)(x25 + 0x20)[0] = x2; *(void*)(x25 + 0x20)[1] = x7;
        }
        *(void*)(x3 + 0x20) = x0;
        *(void*)(x0 + 0x30)[0] = x1; *(void*)(x0 + 0x30)[1] = x2;
        sub_333d80(x0, x1, x2, x3, x4);
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        w1 = *(uint64_t*)0x6e5aa0;
        if (w1 != 0) {
            sub_36bbd0(x0, *(void*)(x0 + 0x28));
            *(void*)(x25)[0] = x2; *(void*)(x25)[1] = x1;
        }
        *(void*)(x0 + 0x28) = x2;
        x1 = stack_10;
        x3 = *(void*)(x1 + 0x88);
        if (x3 != 0) {
            w4 = *(uint64_t*)0x6e5aa0;
            if (w4 != 0) {
                sub_36bbc0(x0, x1, x2, x3, *(void*)(x1 + 0x88));
                *(void*)(x25) = x4;
            }
            *(void*)(x1 + 0x88) = xzr;
            x1 = *(void*)(x3);
            *(void*)(x0 + 0x40) = x1;
            x1 = *(void*)(x3 + 8);
            x1 += x2;
            w4 = *(uint64_t*)0x6e5aa0;
            if (w4 != 0) {
                sub_36bbd0(x0, x1, x2, x3, *(void*)(x0 + 0x48));
                *(void*)(x25)[0] = x1; *(void*)(x25)[1] = x4;
            }
            *(void*)(x0 + 0x48) = x1;
            x1 = *(void*)(x3 + 16);
            x1 = x2 + x1;
            w2 = *(uint64_t*)0x6e5aa0;
            if (w2 != 0) {
                sub_36bbd0(x0, x1, *(void*)(x0 + 0x50));
                *(void*)(x25)[0] = x1; *(void*)(x25)[1] = x2;
            }
            *(void*)(x0 + 0x50) = x1;
        }
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

