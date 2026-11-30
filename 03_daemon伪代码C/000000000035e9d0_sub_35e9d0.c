// sub_35e9d0 at 0x35e9d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35e9d0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_35ea10:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            stack_30 = x30;
            stack_8 = x29;
            sub_332f40(x0, "", 0x1e);
            x0 += 0xec0;
            x1 += 0x550;
            sub_364d90();
            goto label_35ea10;
        }
    }
}

