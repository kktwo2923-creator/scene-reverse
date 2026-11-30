// sub_31e570 at 0x31e570, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31e570()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_31e650:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, w2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            continue;
        }
    }
label_31e598:
    x27 = *(void*)(x1);
    x3 = x1 + 0x20;
    x4 = x1 + 0x24;
    w3 = *(void*)(x3);
    w5 = *(void*)(x4);
    x3 = x5 - x3;
    x3 += x2;
    w6 = *(void*)(x1 + 0x28);
    if (w6 < w3 /* unsigned */) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x3 = xzr;
        while (true) {
            if (w2 > w3 /* unsigned */) {
                x6 = x3 + x5;
                x7 = x0 + 8;
                w8 = *(void*)(x0);
                x8 = x3 + x8;
                x8 &= 0xff;
                x7 = *(void*)(x7 + (x8 << 3));
                w8 = *(void*)(x1 + 0x28);
                x8 -= 1;
                x6 = x8 & x6;
                x8 = *(void*)(x1 + 0x30);
                *(void*)(x8 + (x6 << 3)) = x7;
                x3 += 1;
                continue;
            } else {
                break;
            }
            break;
        }
        x1 = x5 + x2;
        *(void*)(x4) = w1;
        w1 = *(void*)(x0);
        x1 = x2 + x1;
        *(void*)(x0) = w1;
        x0 = 1;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
    stack_20 = x30;
    stack_8 = x29;
    w3 = *(void*)(x0)[0]; w4 = *(void*)(x0)[1];
    x3 += x2;
    if (w4 < w3 /* unsigned */) {
        sub_365130("src/dvfsrc_dump/proc/game_opt/disable_cpufreq_limit/sys/kernel/fpsgo/fbt/enable_ceilingThe target frame rate has increas...", 0x22);
        goto label_31e650;
    }
    goto label_31e598;
}

