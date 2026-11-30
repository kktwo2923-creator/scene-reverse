// sub_322900 at 0x322900, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_322900()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    x4 = x0 + 0x28;
    x5 = *(void*)(x4);
    if (x5 == 0) {
label_322930:
        __asm("lsr x5, x1, #0x16");
        *(void*)(x4) = x5;
    } else {
        if (x5 > ((uint64_t)x1 >> 22) /* unsigned */) {
            goto label_322930;
        }
    }
    sub_32c9c0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

