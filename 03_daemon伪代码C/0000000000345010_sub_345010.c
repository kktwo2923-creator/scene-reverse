// sub_345010 at 0x345010, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_345010()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_34522c:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_3451d4:
    x3 = x1 & 0x1fffffffffffffff;
    x3 |= -0x8000000000000000;
    *(void*)(x2) = x3;
    x0 = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    while (true) {
        x27 = *(void*)(x0);
        x2 = x0 + 0x190;
        w2 = *(void*)(x2);
        x3 = x0 + 0x194;
        w4 = *(void*)(x3);
        x5 = x0 + 0x998;
        x5 = *(void*)(x5);
        w3 = *(void*)(x3);
        if (w3 == w4) break;
    }
    if (w4 != w2) {
label_345218:
        sub_365130("/thermal/min_throttle_freq/proc/powerhal_cpu_ctrl/perfserv_freq/sys/kernel/fpsgo/common/fpsgo_enable跟踪目标已满（最多 %d 个）[Thre...", 0x23);
        goto label_34522c;
    }
    if (x5 != 0) {
        goto label_345218;
    }
    if (x1 == 0) {
        sub_36c7b0(x0);
        x1 = stack_8;
        x0 = stack_28;
    }
    x2 = 0x3588;
    x2 = x0 + x2;
    w2 = *(void*)(x2);
    if (w2 != 0) {
        x6 = 1;
    } else {
        x27 += 0x710;
        x2 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
        x4 = *(void*)(x0);
        __asm("sbfx x5, x4, #0x1f, #0x1");
        x5 = x4 + ((uint64_t)x5 >> 27);
        __asm("sbfx x6, x5, #0x5, #0x1b");
        x4 -= (x6 << 5);
        if (((w4 >> 31) & 1) != 0) {
label_345214:
            sub_3331a0();
            goto label_345218;
        } else {
            __asm("sbfx x5, x5, #0x5, #0x1b");
            x6 = 1;
            __asm("lsl x4, x6, x4");
            if (x3 <= x5 /* unsigned */) {
label_345210:
                sub_36bea0();
                goto label_345214;
            } else {
                x2 += (x5 << 2);
                __asm("mvn x3, x4");
                w4 = *(uint64_t*)0x6e65b0;
                if (((w4 >> 0) & 1) == 0) {
                    while (true) {
                        __asm("ldaxr w5, [x2]");
                        x4 = x5 & x3;
                        __asm("stlxr w27, w4, [x2]");
                        if (x27 == 0) break;
                    }
                } else {
                    __asm("mvn x27, x3");
                    __asm("ldclral w27, w4, [x2]");
                }
            }
        }
    }
    x27 += 0x6f0;
    x2 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
    x4 = *(void*)(x0);
    __asm("sbfx x5, x4, #0x1f, #0x1");
    x5 = x4 + ((uint64_t)x5 >> 27);
    __asm("sbfx x7, x5, #0x5, #0x1b");
    x4 -= (x7 << 5);
    if (((w4 >> 31) & 1) != 0) {
label_34520c:
        sub_3331a0();
        goto label_345210;
    }
    __asm("sbfx x5, x5, #0x5, #0x1b");
    __asm("lsl x4, x6, x4");
    if (x3 <= x5 /* unsigned */) {
label_345208:
        sub_36bea0();
        goto label_34520c;
    }
    x2 += (x5 << 2);
    w3 = *(uint64_t*)0x6e65b0;
    if (((w3 >> 0) & 1) == 0) {
        while (true) {
            __asm("ldaxr w5, [x2]");
            x3 = x5 | x4;
            __asm("stlxr w27, w3, [x2]");
            if (x27 == 0) break;
        }
    } else {
        __asm("ldsetal w4, w3, [x2]");
    }
    x2 = *(uint64_t*)0x6be5e8;
    *(void*)(x0 + 8) = x2;
    x2 = x0;
    *(uint64_t*)0x6be5e8 = x0;
    w3 = *(uint64_t*)0x6e65b0;
    if (((w3 >> 0) & 1) == 0) {
        x3 = 1;
        x4 += 0x5f0;
        while (true) {
            __asm("ldaxr w5, [x4]");
            x5 += x3;
            __asm("stlxr w27, w5, [x4]");
            if (x27 == 0) break;
        }
    } else {
        x3 = 1;
        x4 += 0x5f0;
        __asm("ldaddal w3, w5, [x4]");
        x5 += x3;
    }
    x3 = 0x1238;
    x2 += x3;
    x3 = *(void*)(x2);
    __asm("lsr x3, x3, #0x3d");
    __asm("ubfx x3, x3, #0x0, #0x8");
    if (w3 != 0) {
        sub_365130("", 0x28);
        goto label_345208;
    }
    goto label_3451d4;
}

