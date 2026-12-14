// uflow @ 140012738

/* Library Function - Single Match
    protected: virtual int __cdecl std::basic_streambuf<char,struct std::char_traits<char>
   >::uflow(void) __ptr64
   
   Library: Visual Studio 2012 Release */

int __thiscall
std::basic_streambuf<char,std::char_traits<char>_>::uflow
          (basic_streambuf<char,std::char_traits<char>_> *this)

{
  byte *pbVar1;
  int iVar2;
  uint uVar3;
  
  iVar2 = (**(code **)(*(longlong *)this + 0x30))();
  uVar3 = 0xffffffff;
  if (iVar2 != -1) {
    **(int **)(this + 0x50) = **(int **)(this + 0x50) + -1;
    pbVar1 = (byte *)**(longlong **)(this + 0x38);
    **(longlong **)(this + 0x38) = (longlong)(pbVar1 + 1);
    uVar3 = (uint)*pbVar1;
  }
  return uVar3;
}

