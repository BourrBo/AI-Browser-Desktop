// FUN_140039410 @ 140039410

undefined8 FUN_140039410(__uint64 *param_1)

{
  ushort uVar1;
  undefined8 *puVar2;
  ushort *puVar3;
  __uint64 _Var4;
  bool bVar5;
  ulonglong uVar6;
  
  puVar2 = (undefined8 *)param_1[3];
  param_1[3] = (__uint64)(puVar2 + 1);
  puVar3 = (ushort *)*puVar2;
  if ((puVar3 == (ushort *)0x0) || (_Var4 = *(__uint64 *)(puVar3 + 4), _Var4 == 0)) {
    uVar6 = 6;
    param_1[8] = (__uint64)"(null)";
  }
  else {
    bVar5 = __crt_stdio_output::is_wide_character_specifier<wchar_t>
                      (*param_1,*(wchar_t *)((longlong)param_1 + 0x3a),
                       *(length_modifier *)((longlong)param_1 + 0x34));
    param_1[8] = _Var4;
    uVar1 = *puVar3;
    uVar6 = (ulonglong)uVar1;
    if (bVar5) {
      *(undefined1 *)((longlong)param_1 + 0x4c) = 1;
      uVar6 = (ulonglong)(uVar1 >> 1);
      goto LAB_140039478;
    }
  }
  *(undefined1 *)((longlong)param_1 + 0x4c) = 0;
LAB_140039478:
  *(int *)(param_1 + 9) = (int)uVar6;
  return CONCAT71((int7)(uVar6 >> 8),1);
}

