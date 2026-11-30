// sub_343550 at 0x343550, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_343550()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_34358c:
            sub_369af0(x0, x1, x2, x30);
            continue;
        } else {
            stack_20 = x30;
            stack_8 = x29;
            x2 = *(void*)(x26 + 8);
            x2 = *(void*)(x2 + 0x30);
            if (x2 == 0) {
label_343578:
                sub_365130("", 0x16);
                goto label_34358c;
            } else {
                x27 = *(void*)(x2);
                goto label_343578;
            }
        }
    }
}

