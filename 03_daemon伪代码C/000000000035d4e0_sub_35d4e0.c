// sub_35d4e0 at 0x35d4e0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35d4e0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_35d5fc:
            sub_369b70(x0, w1, x2, x30);
            x0 = stack_8;
            x1 = stack_10;
            continue;
        }
    }
    x0 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    if (w1 == 0) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x2 += 0xe0;
        while (true) {
            if (x2 == 0) {
                goto label_35d554;
            } else {
                x3 = *(void*)(x2 + 0x128);
                if (x0 < x3 /* unsigned */) {
label_35d518:
                    x2 = *(void*)(x2 + 0x248);
                    continue;
                } else {
                    x4 = *(void*)(x2 + 0x130);
                    if (x0 >= x4 /* unsigned */) {
                        goto label_35d518;
                    } else {
                        break;
                    }
                }
            }
        }
        __asm("sxtw x2, w1");
        x0 = x3 + x2;
        if (x4 < x0 /* unsigned */) {
label_35d5e8:
            sub_365130("et/foreground/cgroup.procs/sys/block/zram0/low_compress_ratiofailed to read from perf reader: %v[scx] verifier busy (EAG...", 0x21);
            goto label_35d5fc;
        } else {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
label_35d554:
    x0 += 0xbe0;
    sub_30b8d0(x0, w1);
    x0 += 0x720;
    x0 = sub_3003b0(x0, *(uint64_t*)0x6babf0, stack_50);
    stack_2f = w1;
    x1 = *(void*)(x0);
    x0 += 0xbe0;
    sub_30bda0(x0, x1);
    w0 = stack_2f;
    if (((w0 >> 0) & 1) != 0) {
        x0 = stack_30;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x0 += 0xe0;
        while (true) {
            if (x0 != 0) {
                x0 = *(void*)(x0 + 0x248);
                continue;
            } else {
                break;
            }
            break;
        }
        sub_365130("", 0x2e);
        goto label_35d5e8;
    }
}

