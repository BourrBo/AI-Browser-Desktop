// FUN_140034b40 @ 140034b40

ulonglong FUN_140034b40(undefined8 *param_1)

{
  longlong *plVar1;
  FILE *pFVar2;
  undefined8 uVar3;
  ulonglong uVar4;
  
  plVar1 = (longlong *)param_1[1];
  pFVar2 = *(FILE **)*param_1;
  uVar3 = FUN_140044cdc(pFVar2);
  uVar4 = FUN_140034c5c(*(wchar_t **)param_1[2],*(ulonglong *)param_1[3],*(ulonglong *)param_1[4],
                        *(FILE **)*param_1,(longlong *)param_1[1]);
  FUN_140044da4((char)uVar3,pFVar2,plVar1);
  return uVar4;
}

