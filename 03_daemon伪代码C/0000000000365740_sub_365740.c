// sub_365740 at 0x365740, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_365740()
{
    stack_80 = x30;
    stack_8 = x29;
    x3 = *(void*)(x28 + 0x30);
    x4 = *(void*)(x3 + 0x108);
    x4 += 1;
    *(void*)(x3 + 0x108) = w4;
    x3 = sp + 0x80;
    x4 = *(void*)(x28 + 0x68);
    if (x3 > x4 /* unsigned */) {
        sub_365130("exitsyscall: syscall frame is no longer validunsafe.String: ptr is nil and len is not zero", 0x2d);
        __halt(); /* stops here */
    } else {
        stack_28 = x28;
        *(void*)(x28 + 0xa8) = xzr;
        x3 = *(uint64_t*)0x6bd68c;
        x4 = 0x7fffffff;
        if (w3 == w4) {
            x0 += 0x28;
            sub_3699f0(x0);
        }
        x0 = stack_28;
        x3 = *(void*)(x0 + 0x188);
        if (x3 != 0) {
label_3657f4:
            sub_339050(x0, 3, 2);
            x0 = stack_28;
        } else {
            x3 = x0 + 0x90;
            w4 = *(uint64_t*)0x6e55b0;
            if (((w4 >> 0) & 1) == 0) {
                x1 = 3;
                x2 = 2;
                while (true) {
                    __asm("ldaxr w27, [x3]");
                    if (w27 != w1) {
                        break;
                    } else {
                        __asm("stlxr w27, w2, [x3]");
                        if (x27 == 0) break;
                        continue;
                    }
                    break;
                }
                __asm("cset x4, eq");
            } else {
                x1 = 3;
                x2 = 2;
                __asm("sxtw x27, w1");
                __asm("casal w27, w2, [x3]");
                __asm("cset x4, eq");
            }
            if (((w4 >> 0) & 1) == 0) {
                goto label_3657f4;
            }
        }
        x2 = *(void*)(x0 + 0x30);
        x3 = *(void*)(x2 + 0xe0);
        x4 = xzr;
        *(void*)(x2 + 0xe0) = x4;
        x2 = *(void*)(x0 + 0x30);
        x2 = *(void*)(x2 + 0xd0);
        stack_20 = x2;
        if (x2 == 0) {
            x0 = &sub_340410;
            stack_40[0] = x0; stack_40[1] = x3;
            x0 = sp + 0x40;
            sub_3699f0(x0);
            x0 = stack_28;
            x1 = *(void*)(x0 + 0x30);
            x1 = *(void*)(x1 + 0xd0);
            stack_20 = x1;
        } else {
            w2 = *(uint64_t*)0x6bd530;
            if (((w2 >> 0) & 1) != 0) {
                x0 = sub_3596d0();
                x2 = x0;
                x0 = stack_28;
            } else {
                x1 = xzr;
                x2 = xzr;
            }
            if (x1 != 0) {
                x3 = &sub_3404f0;
                stack_50 = x3;
                x3 = sp + 0x20;
                stack_58[0] = x3; stack_58[1] = x0;
                stack_68[0] = x2; stack_68[1] = x1;
                x0 = sp + 0x50;
                sub_3699f0(x0);
                x0 = stack_28;
            }
        }
        x2 = stack_20;
        if (x2 == 0) {
            x1 = *(void*)(x0 + 0x30);
            x2 = *(void*)(x1 + 0x108);
            x2 -= 1;
            x0 += 0x30;
            sub_369970(x0, x1, w2);
            x1 = stack_28;
            *(void*)(x1 + 0x68) = xzr;
            x2 = *(void*)(x1 + 0x30);
            x2 = *(void*)(x2 + 0xd0);
            w3 = *(void*)(x2 + 0x14);
            x3 += 1;
            *(void*)(x2 + 0x14) = w3;
            *(void*)(x1 + 0xb7) = wzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            w2 = *(uint64_t*)0x6aa484;
            if (((w2 >> 0) & 1) != 0) {
                x1 = &sub_3403d0;
                stack_30[0] = x1; stack_30[1] = x0;
                x0 = sp + 0x30;
                sub_3699f0(x0);
                x0 = stack_28;
            }
            x2 = stack_20;
            w3 = *(void*)(x2 + 0x14);
            x3 += 1;
            *(void*)(x2 + 0x14) = w3;
            *(void*)(x0 + 0x68) = xzr;
            x2 = *(void*)(x0 + 0x30);
            x3 = *(void*)(x2 + 0x108);
            x3 -= 1;
            *(void*)(x2 + 0x108) = w3;
            w2 = *(void*)(x0 + 0xb1);
            if (((w2 >> 0) & 1) == 0) {
                x2 = *(void*)(x0);
                x2 += 0x3a0;
                *(void*)(x0 + 16) = x2;
            } else {
                x2 = -0x522;
                *(void*)(x0 + 16) = x2;
            }
            *(void*)(x0 + 0xb7) = wzr;
            w2 = *(uint64_t*)0x6bd618;
            if (((w2 >> 0) & 1) != 0) {
                x0 = sub_357870(x0, 1);
                if (((w0 >> 0) & 1) == 0) {
                    x0 += 0xc0;
                    sub_369970();
                }
            }
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
}

