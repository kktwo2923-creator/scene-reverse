// sub_35e950 at 0x35e950, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35e950()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_35e980:
            sub_369b70(x0, x1, x2, x30);
            continue;
        } else {
            stack_20 = x30;
            stack_8 = x29;
            x0 += 0xec0;
            x1 += 0x540;
            sub_364d90();
            goto label_35e980;
        }
    }
}

