// sub_323590 at 0x323590, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_323590()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    stack_28 = x0;
    x27 = *(void*)(x0);
    x27 = x0 + 0x10000;
    w1 = *(void*)(x27 + 0x140);
    stack_10 = w1;
    x2 += 0xbb8;
    w3 = *(uint64_t*)0x6babb8;
    while (true) {
        if (w3 >= 0x110 /* unsigned */) {
            goto label_32367c;
        } else {
            stack_14 = w3;
            x4 = 0x102e0;
            x4 = x0 + x4;
            __asm("ubfx x5, x3, #0x1, #0x8");
            x4 += (x5 << 8);
            if (((w3 >> 0) & 1) != 0) {
                x2 = x4 + 8;
                __asm("ubfx x1, x1, #0x1, #0x1");
                x3 = 1;
                x1 = x3 - x1;
                x1 = 0x28;
                __asm("csel x1, x1, xzr, ne");
                sub_3302e0(x2 + x1);
            } else {
                x2 = x4 + 0x58;
                __asm("ubfx x1, x1, #0x1, #0x1");
                x3 = 1;
                x1 = x3 - x1;
                x1 = 0x28;
                __asm("csel x1, x1, xzr, ne");
                sub_3302e0(x2 + x1);
            }
            if (x0 == 0) {
                w4 = stack_14;
                x3 = x4 + 1;
                x0 = stack_28;
                w1 = stack_10;
                x2 += 0xbb8;
                continue;
            } else {
                break;
            }
        }
    }
    x1 += 0xbb8;
    w2 = *(uint64_t*)0x6babb8;
    w3 = stack_14;
    while (true) {
        if (w2 >= w3 /* unsigned */) {
            break;
        } else {
            w4 = *(uint64_t*)0x6e55b0;
            if (((w4 >> 0) & 1) == 0) {
                while (true) {
                    __asm("ldaxr w27, [x1]");
                    if (w27 != w2) {
                        break;
                    } else {
                        __asm("stlxr w27, w3, [x1]");
                        if (x27 == 0) break;
                        continue;
                    }
                    break;
                }
                __asm("cset x4, eq");
            } else {
                __asm("sxtw x27, w2");
                __asm("casal w27, w3, [x1]");
                __asm("cset x4, eq");
            }
            if (((w4 >> 0) & 1) == 0) {
                w2 = *(void*)(x1);
                continue;
            } else {
                break;
            }
            break;
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_32367c:
    w1 = *(void*)(x2);
    while (true) {
        wzr = w1 + 1;
        if (wzr >= 0 /* unsigned */) {
            break;
        } else {
            w3 = *(uint64_t*)0x6e55b0;
            if (((w3 >> 0) & 1) == 0) {
                x3 = -1;
                while (true) {
                    __asm("ldaxr w27, [x2]");
                    if (w27 != w1) {
                        break;
                    } else {
                        __asm("stlxr w27, w3, [x2]");
                        if (x27 == 0) break;
                        continue;
                    }
                    break;
                }
                __asm("cset x4, eq");
            } else {
                x3 = -1;
                __asm("sxtw x27, w1");
                __asm("casal w27, w3, [x2]");
                __asm("cset x4, eq");
            }
            if (((w4 >> 0) & 1) == 0) {
                w1 = *(void*)(x2);
                continue;
            } else {
                break;
            }
            break;
        }
        break;
    }
    x0 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

