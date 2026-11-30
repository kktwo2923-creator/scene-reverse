// sub_33b110 at 0x33b110, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33b110()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    x0 = sub_33aad0(xzr, xzr, -1);
    stack_28 = x0;
    x0 = sub_340ab0(0x1000);
    stack_30 = x0;
    x3 = &sub_36bba0;
    x3 += 4;
    *(void*)(x0 + 0x40) = x3;
    x3 = *(void*)(x0 + 8);
    x3 -= 0x20;
    *(void*)(x0 + 0x38) = x3;
    *(void*)(x0 + 0x58) = xzr;
    x4 = x0;
    *(void*)(x0 + 0x48) = x4;
    x4 = *(void*)(x0 + 0x40);
    *(void*)(x0 + 0x68)[0] = x3; *(void*)(x0 + 0x68)[1] = x4;
    x3 = *(void*)(x0 + 0x38);
    sub_339050(x0, xzr, 11, x3);
    w3 = *(uint64_t*)0x6e6aa0;
    if (w3 != 0) {
        x0 = stack_30;
        sub_36bbd0(x0, *(void*)(x0 + 0x30));
        x2 = stack_28;
        *(void*)(x25)[0] = x2; *(void*)(x25)[1] = x1;
    } else {
        x0 = stack_30;
        x2 = stack_28;
    }
    *(void*)(x0 + 0x30) = x2;
    x27 = *(void*)(x2);
    w1 = *(uint64_t*)0x6e6aa0;
    if (w1 != 0) {
        x0 = sub_36bbd0(x0, *(void*)(x2 + 0xb8));
        *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x1;
    }
    *(void*)(x2 + 0xb8) = x0;
    x1 = 0x101;
    x27 = x2 + 0x119;
    *(void*)(x27) = w1;
    w1 = *(void*)(x2 + 0x28c);
    x1 += 1;
    *(void*)(x2 + 0x28c) = w1;
    x1 = x0;
    *(void*)(x2 + 0x180) = x1;
    *(void*)(x0 + 0xd0) = x2;
    w2 = *(uint64_t*)0x6e65b0;
    if (((w2 >> 0) & 1) == 0) {
        x2 = 1;
        x3 += 0x580;
        while (true) {
            __asm("ldaxr x4, [x3]");
            x4 += x2;
            __asm("stlxr w27, x4, [x3]");
            if (x27 == 0) break;
        }
    } else {
        x2 = 1;
        x3 += 0x580;
        __asm("ldaddal x2, x4, [x3]");
        x4 += x2;
    }
    sub_337f10(x0, x1, x2, x3, x4);
    w1 = *(uint64_t*)0x6e65b0;
    if (((w1 >> 0) & 1) == 0) {
        x1 = 1;
        x2 += 0x5e0;
        while (true) {
            __asm("ldaxr w3, [x2]");
            x3 += x1;
            __asm("stlxr w27, w3, [x2]");
            if (x27 == 0) break;
        }
    } else {
        x1 = 1;
        x2 += 0x5e0;
        __asm("ldaddal w1, w3, [x2]");
        x3 += x1;
    }
    sub_33b7b0(stack_28);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

